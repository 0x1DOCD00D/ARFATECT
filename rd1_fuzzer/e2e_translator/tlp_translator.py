"""General, automated Scala 3 VLP-AST-to-TLP translator across boundaries K1, K2, K4, K5.

Consumes ONLY a parsed `VLPProgram` AST (read from a standalone Scala 3 VLP source file)
and mechanically lowers it—without bug-specific special cases—into:
  - K1: Closed match-type + `scala.compiletime.ops` type-level function (`constValue`)
  - K2: Higher-kinded type lambda (`[X <: T] =>> ...`) passed into an abstract HKT hole
  - K4: `inline def` / `inline if` / `inline match` compile-time specialization
  - K5: Dependent match-type witness method with branch-provenance carriers (`Br0`..`BrK`)
        for parameter-scrutinizing `match` VLPs (zero `asInstanceOf` casts).
"""

from __future__ import annotations

from dataclasses import dataclass
from typing import Dict, List, Tuple

from vlp_ast import (
    BinOp,
    ConstRefPat,
    Expr,
    IfExpr,
    Lit,
    LitPat,
    MatchExpr,
    UnOp,
    VLPProgram,
    Var,
    WildcardPat,
    format_expr_scala,
    format_lit_scala,
)


OPS_PKG = {
    "Int": "scala.compiletime.ops.int",
    "Long": "scala.compiletime.ops.long",
    "Float": "scala.compiletime.ops.float",
    "Double": "scala.compiletime.ops.double",
    "String": "scala.compiletime.ops.string",
    "Boolean": "scala.compiletime.ops.boolean",
}

INT_LONG_BINOP_MAP = {
    "+": "+",
    "-": "-",
    "*": "*",
    "/": "/",
    "%": "%",
    "<": "<",
    "<=": "<=",
    ">": ">",
    ">=": ">=",
    "min": "Min",
    "max": "Max",
    "<<": "<<",
    ">>": ">>",
    ">>>": ">>>",
    "&": "BitwiseAnd",
    "|": "BitwiseOr",
    "^": "^",
}

FLOAT_DOUBLE_BINOP_MAP = {
    "+": "+",
    "-": "-",
    "*": "*",
    "/": "/",
    "%": "%",
    "<": "<",
    "<=": "<=",
    ">": ">",
    ">=": ">=",
    "min": "Min",
    "max": "Max",
}

BOOL_BINOP_MAP = {
    "&&": "&&",
    "||": "||",
    "^": "^",
}


def infer_type(e: Expr, env: Dict[str, str]) -> str:
    if isinstance(e, Lit):
        return e.ty
    if isinstance(e, Var):
        return env[e.name]
    if isinstance(e, UnOp):
        return infer_type(e.arg, env)
    if isinstance(e, BinOp):
        if e.op in ("==", "!=", "<", "<=", ">", ">=", "&&", "||"):
            return "Boolean"
        lt = infer_type(e.left, env)
        rt = infer_type(e.right, env)
        if "Double" in (lt, rt):
            return "Double"
        if "Float" in (lt, rt):
            return "Float"
        if "Long" in (lt, rt):
            return "Long"
        return lt
    if isinstance(e, IfExpr):
        return infer_type(e.then_br, env)
    if isinstance(e, MatchExpr):
        return infer_type(e.cases[0].body, env)
    raise ValueError(f"Cannot infer type of {e!r}")


def _uses_math_call(e: Expr) -> bool:
    if isinstance(e, (Lit, Var)):
        return False
    if isinstance(e, UnOp):
        return e.op == "abs" or _uses_math_call(e.arg)
    if isinstance(e, BinOp):
        return e.op in ("min", "max") or _uses_math_call(e.left) or _uses_math_call(e.right)
    if isinstance(e, IfExpr):
        return _uses_math_call(e.cond) or _uses_math_call(e.then_br) or _uses_math_call(e.else_br)
    if isinstance(e, MatchExpr):
        return _uses_math_call(e.scrutinee) or any(_uses_math_call(c.body) for c in e.cases)
    return False


class TypeLifter:
    """Lifts VLP expressions to Scala 3 type expressions, hoisting nested matches."""

    def __init__(self, env: Dict[str, str], param_decls: List[Tuple[str, str]]):
        self.env = env
        self.param_decls = param_decls
        self.helper_defs: List[str] = []
        self.match_counter = 0

    def lift(self, e: Expr, var_map: Dict[str, str]) -> str:
        if isinstance(e, Lit):
            return format_lit_scala(e)
        if isinstance(e, Var):
            return var_map[e.name]
        if isinstance(e, UnOp):
            ty = infer_type(e.arg, self.env)
            inner = self.lift(e.arg, var_map)
            if e.op == "!":
                return f"scala.compiletime.ops.boolean.![{inner}]"
            if e.op == "-":
                return f"{OPS_PKG[ty]}.Negate[{inner}]"
            if e.op == "abs":
                return f"{OPS_PKG[ty]}.Abs[{inner}]"
            raise ValueError(f"Unsupported UnOp: {e.op}")
        if isinstance(e, BinOp):
            lt = self.lift(e.left, var_map)
            rt = self.lift(e.right, var_map)
            if e.op in ("==", "!="):
                return f"scala.compiletime.ops.any.`{e.op}`[{lt}, {rt}]"
            lty = infer_type(e.left, self.env)
            if lty in ("Int", "Long"):
                op_name = INT_LONG_BINOP_MAP[e.op]
                return f"{OPS_PKG[lty]}.`{op_name}`[{lt}, {rt}]"
            if lty in ("Float", "Double"):
                op_name = FLOAT_DOUBLE_BINOP_MAP[e.op]
                return f"{OPS_PKG[lty]}.`{op_name}`[{lt}, {rt}]"
            if lty == "Boolean":
                op_name = BOOL_BINOP_MAP[e.op]
                return f"scala.compiletime.ops.boolean.`{op_name}`[{lt}, {rt}]"
            if lty == "String" and e.op == "+":
                return f"scala.compiletime.ops.string.+[{lt}, {rt}]"
            raise ValueError(f"Unsupported BinOp: {e.op} on {lty}")
        if isinstance(e, IfExpr):
            ct = self.lift(e.cond, var_map)
            tt = self.lift(e.then_br, var_map)
            et = self.lift(e.else_br, var_map)
            return f"If[{ct}, {tt}, {et}]"
        if isinstance(e, MatchExpr):
            sc = self.lift(e.scrutinee, var_map)
            mname = f"MatchH_{self.match_counter}"
            self.match_counter += 1
            extra_decls = ", ".join(f"{tv} <: {pty}" for tv, pty in self.param_decls)
            extra_args = ", ".join(tv for tv, _ in self.param_decls)
            case_lines = []
            for c in e.cases:
                if isinstance(c.pat, LitPat):
                    ps = format_lit_scala(c.pat.lit)
                elif isinstance(c.pat, ConstRefPat):
                    ps = var_map[c.pat.name]
                else:
                    ps = "_"
                bs = self.lift(c.body, var_map)
                case_lines.append(f"    case {ps} => {bs}")
            decl = f"  type {mname}[S, {extra_decls}] = S match\n" + "\n".join(case_lines)
            self.helper_defs.append(decl)
            return f"{mname}[{sc}, {extra_args}]"
        raise ValueError(f"Unsupported Expr: {e!r}")


def format_inline_expr(e: Expr, math_vars: set[str], indent: int = 4) -> str:
    """Mechanically transform VLP Expr into its K4 `inline if` / `inline match` form."""
    if isinstance(e, Lit):
        return format_lit_scala(e)
    if isinstance(e, Var):
        return e.name
    if isinstance(e, UnOp):
        inner = format_inline_expr(e.arg, math_vars, indent)
        if e.op == "abs":
            return f"math.abs({inner})"
        return f"({e.op}({inner}))"
    if isinstance(e, BinOp):
        ls = format_inline_expr(e.left, math_vars, indent)
        rs = format_inline_expr(e.right, math_vars, indent)
        if e.op in ("min", "max"):
            return f"math.{e.op}({ls}, {rs})"
        return f"({ls} {e.op} {rs})"
    if isinstance(e, IfExpr):
        cs = format_inline_expr(e.cond, math_vars, indent)
        ts = format_inline_expr(e.then_br, math_vars, indent)
        es = format_inline_expr(e.else_br, math_vars, indent)
        cond_has_math = _uses_math_call(e.cond) or any(
            isinstance(v, Var) and v.name in math_vars for v in _walk_expr(e.cond)
        )
        kw = "if" if cond_has_math else "inline if"
        return f"({kw} {cs} then {ts} else {es})"
    if isinstance(e, MatchExpr):
        sc = format_inline_expr(e.scrutinee, math_vars, indent)
        pad = " " * (indent + 2)
        case_lines = []
        for c in e.cases:
            if isinstance(c.pat, LitPat):
                ps = format_lit_scala(c.pat.lit)
            elif isinstance(c.pat, ConstRefPat):
                ps = c.pat.name
            else:
                ps = "_"
            bs = format_inline_expr(c.body, math_vars, indent + 4)
            case_lines.append(f"{pad}case {ps} => {bs}")
        close_pad = " " * indent
        return f"(inline {sc} match {{\n" + "\n".join(case_lines) + f"\n{close_pad}}})"
    raise ValueError(f"Unknown Expr: {e!r}")


def _walk_expr(e: Expr):
    yield e
    if isinstance(e, UnOp):
        yield from _walk_expr(e.arg)
    elif isinstance(e, BinOp):
        yield from _walk_expr(e.left)
        yield from _walk_expr(e.right)
    elif isinstance(e, IfExpr):
        yield from _walk_expr(e.cond)
        yield from _walk_expr(e.then_br)
        yield from _walk_expr(e.else_br)
    elif isinstance(e, MatchExpr):
        yield from _walk_expr(e.scrutinee)
        for c in e.cases:
            yield from _walk_expr(c.body)


@dataclass
class TranslatedProgram:
    prog_id: str
    category: str
    has_k5: bool
    k1_k2_k4_k5_scala: str


def _can_emit_k5(prog: VLPProgram) -> bool:
    """K5 dependent match-type witness applies when a 1-arg VLP directly matches its param."""
    fn = prog.func
    if len(fn.params) != 1 or len(fn.lets) != 0:
        return False
    if not isinstance(fn.body, MatchExpr):
        return False
    if not isinstance(fn.body.scrutinee, Var):
        return False
    return fn.body.scrutinee.name == fn.params[0][0]


def translate_program(prog: VLPProgram) -> TranslatedProgram:
    """Mechanically translate a parsed VLPProgram AST into K1, K2, K4, and (if match) K5."""
    fn = prog.func
    env: Dict[str, str] = {}
    var_map: Dict[str, str] = {}

    tparams: List[Tuple[str, str]] = []
    for pname, pty in fn.params:
        env[pname] = pty
        tvar = f"P_{pname}"
        var_map[pname] = tvar
        tparams.append((tvar, pty))

    lifter = TypeLifter(env, tparams)

    const_type_defs: List[str] = []
    const_val_defs: List[str] = []
    for fv in fn.consts:
        env[fv.name] = fv.ty
        t_name = f"T_{fv.name}"
        t_rhs = lifter.lift(fv.expr, var_map)
        var_map[fv.name] = t_name
        const_type_defs.append(f"  type {t_name} = {t_rhs}")
        const_val_defs.append(f"  final val {fv.name}: {fv.ty} = {format_expr_scala(fv.expr, 4)}")

    # Inline let-bindings into type expressions cleanly
    for let in fn.lets:
        env[let.name] = let.ty
        let_t = lifter.lift(let.expr, var_map)
        var_map[let.name] = let_t

    k1_body_type = lifter.lift(fn.body, var_map)
    tparam_decl = ", ".join(f"{tv} <: {pty}" for tv, pty in tparams)

    # K2 HKT Apply wrapper
    if len(tparams) == 1:
        b0 = tparams[0][1]
        k2_apply_decl = f"  type ApplyK2[F[_ <: {b0}], X <: {b0}] = F[X]"
        k2_lambda = f"[{tparams[0][0]} <: {b0}] =>> ComputeK1[{tparams[0][0]}]"
    else:
        b0, b1 = tparams[0][1], tparams[1][1]
        k2_apply_decl = f"  type ApplyK2[F[_ <: {b0}, _ <: {b1}], X <: {b0}, Y <: {b1}] = F[X, Y]"
        k2_lambda = f"[{tparams[0][0]} <: {b0}, {tparams[1][0]} <: {b1}] =>> ComputeK1[{tparams[0][0]}, {tparams[1][0]}]"

    # K4 inline def lowering: emit `inline val` for constant-foldable lets, `val` for math.* lets
    math_vars: set[str] = set()
    k4_lets: List[str] = []
    for let in fn.lets:
        uses_m = _uses_math_call(let.expr) or any(
            isinstance(v, Var) and v.name in math_vars for v in _walk_expr(let.expr)
        )
        if uses_m:
            math_vars.add(let.name)
            kw_let = "val"
        else:
            kw_let = "inline val"
        k4_lets.append(
            f"    {kw_let} {let.name}: {let.ty} = {format_inline_expr(let.expr, math_vars, 4)}"
        )
    k4_params = ", ".join(f"inline {n}: {t}" for n, t in fn.params)
    k4_body = format_inline_expr(fn.body, math_vars, 4)
    k4_block = "\n".join(k4_lets + [f"    {k4_body}"])

    # K5 dependent match-type witness with branch-provenance carriers Br0..BrK (zero casts!)
    has_k5 = _can_emit_k5(prog)
    k5_defs: List[str] = []
    if has_k5:
        assert isinstance(fn.body, MatchExpr)
        p_name, p_ty = fn.params[0]
        k5_defs.append(f"  sealed trait BranchRes {{ def v: {fn.ret_ty} }}")
        for ci in range(len(fn.body.cases)):
            k5_defs.append(f"  final case class Br{ci}(v: {fn.ret_ty}) extends BranchRes")
        mt_cases = []
        fn_cases = []
        for ci, c in enumerate(fn.body.cases):
            if isinstance(c.pat, LitPat):
                pt = format_lit_scala(c.pat.lit)
                mt_cases.append(f"    case {pt} => Br{ci}")
                fn_cases.append(f"    case _: {pt} => Br{ci}({format_expr_scala(c.body, 6)})")
            elif isinstance(c.pat, ConstRefPat):
                pt = var_map[c.pat.name]
                mt_cases.append(f"    case {pt} => Br{ci}")
                fn_cases.append(f"    case _: {pt} => Br{ci}({format_expr_scala(c.body, 6)})")
            else:
                mt_cases.append(f"    case _ => Br{ci}")
                fn_cases.append(f"    case _ => Br{ci}({format_expr_scala(c.body, 6)})")
        k5_defs.append(f"  type MatchK5[X <: {p_ty}] <: BranchRes = X match")
        k5_defs.extend(mt_cases)
        k5_defs.append(f"  def computeK5[X <: {p_ty}]({p_name}: X): MatchK5[X] = {p_name} match")
        k5_defs.extend(fn_cases)

    # Emit call evaluations for K1, K2, K4, K5
    call_lines: List[str] = []
    for ci, call_args in enumerate(prog.test_calls):
        arg_types = [lifter.lift(a, var_map) for a in call_args]
        arg_vals = [format_expr_scala(a, 6) for a in call_args]
        targs_str = ", ".join(arg_types)
        vargs_str = ", ".join(arg_vals)

        call_lines.append(
            f'    emit("K1", {ci}, showVal(scala.compiletime.constValue[ComputeK1[{targs_str}]]))'
        )
        call_lines.append(
            f'    emit("K2", {ci}, showVal(scala.compiletime.constValue[ApplyK2[{k2_lambda}, {targs_str}]]))'
        )
        call_lines.append(
            f'    emit("K4", {ci}, showVal(computeK4({vargs_str})))'
        )
        if has_k5:
            a0_type = arg_types[0]
            call_lines.append(
                f'    try {{ val res: MatchK5[{a0_type}] = computeK5[{a0_type}](scala.compiletime.constValue[{a0_type}]); '
                f'emit("K5", {ci}, showVal(res.v)) }} '
                f'catch {{ case e: ClassCastException => emit("K5_CCE", {ci}, e.getMessage) }}'
            )

    out_lines: List[str] = [
        f"// Automatically translated from {prog.prog_id}.scala by ARFATECT E2E VLP->TLP Translator",
        f"object TLP_{prog.prog_id}:",
        "  type If[C <: Boolean, T, E] = C match",
        "    case true  => T",
        "    case false => E",
        "",
        *const_type_defs,
        *const_val_defs,
        *lifter.helper_defs,
        f"  type ComputeK1[{tparam_decl}] = {k1_body_type}",
        k2_apply_decl,
        "",
        f"  transparent inline def computeK4({k4_params}): Any = {{",
        k4_block,
        "  }",
        "",
        *k5_defs,
        "",
        "  def showVal(v: Any): String = v match {",
        '    case d: Double if d.isNaN => "NaN(Double)"',
        '    case d: Double => s"$d[0x${java.lang.Double.doubleToRawLongBits(d).toHexString}]"',
        '    case f: Float if f.isNaN => "NaN(Float)"',
        '    case f: Float => s"${f}f[0x${java.lang.Float.floatToRawIntBits(f).toHexString}]"',
        '    case other => s"${other.toString}(${other.getClass.getSimpleName})"',
        "  }",
        "",
        '  def emit(boundary: String, callIdx: Int, out: String): Unit =',
        f'    println(s"TLP|{prog.prog_id}|$boundary|$callIdx|$out")',
        "",
        "  def run(): Unit = {",
        *call_lines,
        "  }",
        "",
        "  def main(args: Array[String]): Unit = run()",
    ]
    return TranslatedProgram(
        prog_id=prog.prog_id,
        category=prog.category,
        has_k5=has_k5,
        k1_k2_k4_k5_scala="\n".join(out_lines) + "\n",
    )
