"""Typed AST, Scala 3 VLP pretty-printer, and recursive-descent Scala 3 VLP parser.

Enforces an architectural air-gap between VLP generation and VLP-to-TLP translation:
the generator emits ordinary standalone Scala 3 VLP source files (containing zero
`scala.compiletime`, match-type, `inline`, or singleton-type constructs), and the
translator parses those `.scala` files back into this AST before lowering.
"""

from __future__ import annotations

import re
from dataclasses import dataclass
from typing import List, Optional, Tuple, Union


# ---------------------------------------------------------------------------
# AST Nodes
# ---------------------------------------------------------------------------
@dataclass(frozen=True)
class Lit:
    value: Union[int, float, str, bool]
    ty: str  # Int | Long | Float | Double | Char | String | Boolean


@dataclass(frozen=True)
class Var:
    name: str


@dataclass(frozen=True)
class UnOp:
    op: str  # "-" | "!" | "abs"
    arg: "Expr"


@dataclass(frozen=True)
class BinOp:
    op: str  # + - * / % < <= > >= == != && || ^ & | << >> >>> min max
    left: "Expr"
    right: "Expr"


@dataclass(frozen=True)
class IfExpr:
    cond: "Expr"
    then_br: "Expr"
    else_br: "Expr"


@dataclass(frozen=True)
class LitPat:
    lit: Lit


@dataclass(frozen=True)
class ConstRefPat:
    name: str


@dataclass(frozen=True)
class WildcardPat:
    pass


Pattern = Union[LitPat, ConstRefPat, WildcardPat]


@dataclass(frozen=True)
class MatchCase:
    pat: Pattern
    body: "Expr"


@dataclass(frozen=True)
class MatchExpr:
    scrutinee: "Expr"
    cases: Tuple[MatchCase, ...]


Expr = Union[Lit, Var, UnOp, BinOp, IfExpr, MatchExpr]


@dataclass(frozen=True)
class FinalVal:
    name: str
    ty: str
    expr: Expr


@dataclass(frozen=True)
class LetBinding:
    name: str
    ty: str
    expr: Expr


@dataclass(frozen=True)
class VLPFunction:
    name: str
    params: Tuple[Tuple[str, str], ...]
    ret_ty: str
    consts: Tuple[FinalVal, ...]
    lets: Tuple[LetBinding, ...]
    body: Expr


@dataclass(frozen=True)
class VLPProgram:
    prog_id: str
    category: str
    func: VLPFunction
    test_calls: Tuple[Tuple[Expr, ...], ...]


# ---------------------------------------------------------------------------
# Scala 3 VLP Pretty-Printer
# ---------------------------------------------------------------------------
def format_lit_scala(lit: Lit) -> str:
    if lit.ty == "Int":
        return str(int(lit.value))
    if lit.ty == "Long":
        return f"{int(lit.value)}L"
    if lit.ty == "Float":
        s = repr(float(lit.value))
        if s == "-0.0":
            return "-0.0f"
        if s == "0.0":
            return "0.0f"
        return f"{s}f"
    if lit.ty == "Double":
        s = repr(float(lit.value))
        return s
    if lit.ty == "Char":
        return f"'{lit.value}'"
    if lit.ty == "String":
        esc = str(lit.value).replace("\\", "\\\\").replace('"', '\\"')
        return f'"{esc}"'
    if lit.ty == "Boolean":
        return "true" if lit.value else "false"
    raise ValueError(f"Unsupported literal type: {lit.ty}")


def format_expr_scala(e: Expr, indent: int = 4) -> str:
    if isinstance(e, Lit):
        return format_lit_scala(e)
    if isinstance(e, Var):
        return e.name
    if isinstance(e, UnOp):
        if e.op == "abs":
            return f"math.abs({format_expr_scala(e.arg, indent)})"
        if e.op == "-":
            return f"(-({format_expr_scala(e.arg, indent)}))"
        if e.op == "!":
            return f"(!({format_expr_scala(e.arg, indent)}))"
        raise ValueError(f"Unknown UnOp: {e.op}")
    if isinstance(e, BinOp):
        ls = format_expr_scala(e.left, indent)
        rs = format_expr_scala(e.right, indent)
        if e.op in ("min", "max"):
            return f"math.{e.op}({ls}, {rs})"
        return f"({ls} {e.op} {rs})"
    if isinstance(e, IfExpr):
        cs = format_expr_scala(e.cond, indent)
        ts = format_expr_scala(e.then_br, indent)
        es = format_expr_scala(e.else_br, indent)
        return f"(if {cs} then {ts} else {es})"
    if isinstance(e, MatchExpr):
        sc = format_expr_scala(e.scrutinee, indent)
        pad = " " * (indent + 2)
        case_lines = []
        for c in e.cases:
            if isinstance(c.pat, LitPat):
                ps = format_lit_scala(c.pat.lit)
            elif isinstance(c.pat, ConstRefPat):
                ps = c.pat.name
            else:
                ps = "_"
            bs = format_expr_scala(c.body, indent + 4)
            case_lines.append(f"{pad}case {ps} => {bs}")
        inner = "\n".join(case_lines)
        close_pad = " " * indent
        return f"({sc} match {{\n{inner}\n{close_pad}}})"
    raise ValueError(f"Unknown Expr: {e!r}")


def emit_vlp_scala(prog: VLPProgram) -> str:
    """Emit a pure, standalone, runnable Scala 3 VLP source file."""
    fn = prog.func
    lines: List[str] = [
        f"// ARFATECT E2E VLP Program: {prog.prog_id} (category: {prog.category})",
        f"object {prog.prog_id}:",
    ]
    for fv in fn.consts:
        lines.append(f"  final val {fv.name}: {fv.ty} = {format_expr_scala(fv.expr, 4)}")

    params_str = ", ".join(f"{n}: {t}" for n, t in fn.params)
    lines.append(f"  def {fn.name}({params_str}): {fn.ret_ty} = {{")
    for let in fn.lets:
        lines.append(f"    val {let.name}: {let.ty} = {format_expr_scala(let.expr, 4)}")
    lines.append(f"    {format_expr_scala(fn.body, 4)}")
    lines.append("  }")
    lines.append("")
    lines.append("  def showVal(v: Any): String = v match {")
    lines.append('    case d: Double if d.isNaN => "NaN(Double)"')
    lines.append('    case d: Double => s"$d[0x${java.lang.Double.doubleToRawLongBits(d).toHexString}]"')
    lines.append('    case f: Float if f.isNaN => "NaN(Float)"')
    lines.append('    case f: Float => s"${f}f[0x${java.lang.Float.floatToRawIntBits(f).toHexString}]"')
    lines.append('    case other => s"${other.toString}(${other.getClass.getSimpleName})"')
    lines.append("  }")
    lines.append("")
    lines.append("  def main(args: Array[String]): Unit = {")
    for i, call_args in enumerate(prog.test_calls):
        args_str = ", ".join(format_expr_scala(a, 6) for a in call_args)
        lines.append(f'    println(s"CALL|{prog.prog_id}|{i}|${{showVal({fn.name}({args_str}))}}")')
    lines.append("  }")
    return "\n".join(lines) + "\n"


# ---------------------------------------------------------------------------
# Recursive-Descent Scala 3 VLP Source Parser
# ---------------------------------------------------------------------------
TOKEN_SPEC = [
    ("COMMENT", r"//[^\n]*"),
    ("WS", r"[ \t\r\n]+"),
    ("FLOAT", r"-?(?:\d+\.\d+(?:[eE][+-]?\d+)?)[fF]\b"),
    ("DOUBLE", r"-?(?:\d+\.\d+(?:[eE][+-]?\d+)?)\b"),
    ("LONG", r"-?\d+[lL]\b"),
    ("INT", r"-?\d+\b"),
    ("CHAR", r"'(?:\\.|[^'\\])'"),
    ("STRING", r'"(?:\\.|[^"\\])*"'),
    ("OP3", r">>>"),
    ("OP2", r"<=|>=|==|!=|&&|\|\||<<|>>|=>"),
    ("IDENT", r"[A-Za-z_][A-Za-z0-9_]*"),
    ("PUNCT", r"[(){}:,;.+\-*/%<>^&|!]"),
]
TOKEN_RE = re.compile("|".join(f"(?P<{name}>{pat})" for name, pat in TOKEN_SPEC))


@dataclass(frozen=True)
class Tok:
    kind: str
    text: str


def tokenize_expr(src: str) -> List[Tok]:
    out: List[Tok] = []
    pos = 0
    while pos < len(src):
        m = TOKEN_RE.match(src, pos)
        if not m:
            raise SyntaxError(f"Unexpected char at {pos}: {src[pos:pos+25]!r}")
        kind = m.lastgroup
        text = m.group()
        pos = m.end()
        if kind in ("WS", "COMMENT"):
            continue
        out.append(Tok(kind, text))
    return out


class ExprParser:
    def __init__(self, toks: List[Tok]):
        self.toks = toks
        self.i = 0

    def peek(self, offset: int = 0) -> Optional[Tok]:
        j = self.i + offset
        return self.toks[j] if 0 <= j < len(self.toks) else None

    def pop(self) -> Tok:
        t = self.toks[self.i]
        self.i += 1
        return t

    def expect_text(self, text: str) -> Tok:
        t = self.pop()
        if t.text != text:
            raise SyntaxError(f"Expected {text!r}, got {t!r}")
        return t

    def parse_expr(self) -> Expr:
        return self.parse_match()

    def parse_match(self) -> Expr:
        e = self.parse_if()
        while self.peek() and self.peek().text == "match":
            self.pop()
            self.expect_text("{")
            cases: List[MatchCase] = []
            while self.peek() and self.peek().text == "case":
                self.pop()
                pat = self.parse_pattern()
                self.expect_text("=>")
                body = self.parse_expr()
                cases.append(MatchCase(pat, body))
            self.expect_text("}")
            e = MatchExpr(e, tuple(cases))
        return e

    def parse_pattern(self) -> Pattern:
        t = self.peek()
        assert t is not None
        if t.text == "_":
            self.pop()
            return WildcardPat()
        if t.kind in ("INT", "LONG", "FLOAT", "DOUBLE", "CHAR", "STRING") or t.text in ("true", "false"):
            return LitPat(self.parse_literal())
        if t.kind == "IDENT":
            self.pop()
            return ConstRefPat(t.text)
        raise SyntaxError(f"Unexpected pattern token: {t!r}")

    def parse_if(self) -> Expr:
        if self.peek() and self.peek().text == "if":
            self.pop()
            cond = self.parse_expr()
            self.expect_text("then")
            tbr = self.parse_expr()
            self.expect_text("else")
            ebr = self.parse_expr()
            return IfExpr(cond, tbr, ebr)
        return self.parse_or()

    def parse_or(self) -> Expr:
        e = self.parse_and()
        while self.peek() and self.peek().text == "||":
            op = self.pop().text
            e = BinOp(op, e, self.parse_and())
        return e

    def parse_and(self) -> Expr:
        e = self.parse_bitor()
        while self.peek() and self.peek().text == "&&":
            op = self.pop().text
            e = BinOp(op, e, self.parse_bitor())
        return e

    def parse_bitor(self) -> Expr:
        e = self.parse_bitxor()
        while self.peek() and self.peek().text == "|":
            op = self.pop().text
            e = BinOp(op, e, self.parse_bitxor())
        return e

    def parse_bitxor(self) -> Expr:
        e = self.parse_bitand()
        while self.peek() and self.peek().text == "^":
            op = self.pop().text
            e = BinOp(op, e, self.parse_bitand())
        return e

    def parse_bitand(self) -> Expr:
        e = self.parse_eq()
        while self.peek() and self.peek().text == "&":
            op = self.pop().text
            e = BinOp(op, e, self.parse_eq())
        return e

    def parse_eq(self) -> Expr:
        e = self.parse_cmp()
        while self.peek() and self.peek().text in ("==", "!="):
            op = self.pop().text
            e = BinOp(op, e, self.parse_cmp())
        return e

    def parse_cmp(self) -> Expr:
        e = self.parse_shift()
        while self.peek() and self.peek().text in ("<", "<=", ">", ">="):
            op = self.pop().text
            e = BinOp(op, e, self.parse_shift())
        return e

    def parse_shift(self) -> Expr:
        e = self.parse_add()
        while self.peek() and self.peek().text in ("<<", ">>", ">>>"):
            op = self.pop().text
            e = BinOp(op, e, self.parse_add())
        return e

    def parse_add(self) -> Expr:
        e = self.parse_mul()
        while self.peek() and self.peek().text in ("+", "-"):
            op = self.pop().text
            e = BinOp(op, e, self.parse_mul())
        return e

    def parse_mul(self) -> Expr:
        e = self.parse_unary()
        while self.peek() and self.peek().text in ("*", "/", "%"):
            op = self.pop().text
            e = BinOp(op, e, self.parse_unary())
        return e

    def parse_unary(self) -> Expr:
        t = self.peek()
        if t and t.text in ("-", "!"):
            op = self.pop().text
            return UnOp(op, self.parse_unary())
        return self.parse_primary()

    def parse_literal(self) -> Lit:
        t = self.pop()
        if t.kind == "INT":
            return Lit(int(t.text), "Int")
        if t.kind == "LONG":
            return Lit(int(t.text[:-1]), "Long")
        if t.kind == "FLOAT":
            return Lit(float(t.text[:-1]), "Float")
        if t.kind == "DOUBLE":
            return Lit(float(t.text), "Double")
        if t.kind == "CHAR":
            return Lit(t.text[1:-1], "Char")
        if t.kind == "STRING":
            raw = t.text[1:-1].replace('\\"', '"').replace("\\\\", "\\")
            return Lit(raw, "String")
        if t.text in ("true", "false"):
            return Lit(t.text == "true", "Boolean")
        raise SyntaxError(f"Expected literal, got {t!r}")

    def parse_primary(self) -> Expr:
        t = self.peek()
        assert t is not None, "Unexpected EOF in expression"
        if t.text == "(":
            self.pop()
            inner = self.parse_expr()
            self.expect_text(")")
            return inner
        if t.kind in ("INT", "LONG", "FLOAT", "DOUBLE", "CHAR", "STRING") or t.text in ("true", "false"):
            return self.parse_literal()
        if t.kind == "IDENT":
            # Handle math.min / math.max / math.abs
            if t.text == "math" and self.peek(1) and self.peek(1).text == ".":
                self.pop()  # math
                self.pop()  # .
                fn_name = self.pop().text
                self.expect_text("(")
                if fn_name == "abs":
                    a = self.parse_expr()
                    self.expect_text(")")
                    return UnOp("abs", a)
                if fn_name in ("min", "max"):
                    a = self.parse_expr()
                    self.expect_text(",")
                    b = self.parse_expr()
                    self.expect_text(")")
                    return BinOp(fn_name, a, b)
                raise SyntaxError(f"Unsupported math.{fn_name}")
            self.pop()
            return Var(t.text)
        raise SyntaxError(f"Unexpected primary token: {t!r}")


def parse_expr_str(expr_src: str) -> Expr:
    toks = tokenize_expr(expr_src)
    p = ExprParser(toks)
    e = p.parse_expr()
    if p.i != len(toks):
        raise SyntaxError(f"Trailing tokens in {expr_src!r}: {toks[p.i:]}")
    return e


def parse_arg_list(args_src: str) -> Tuple[Expr, ...]:
    toks = tokenize_expr(args_src)
    p = ExprParser(toks)
    args: List[Expr] = []
    while p.i < len(toks):
        args.append(p.parse_expr())
        if p.peek() and p.peek().text == ",":
            p.pop()
    return tuple(args)


def parse_vlp_scala(source: str) -> VLPProgram:
    """Parse a standalone Scala 3 VLP source file back into a typed VLPProgram AST."""
    cat_m = re.search(r"// ARFATECT E2E VLP Program: (\w+) \(category: (\w+)\)", source)
    category = cat_m.group(2) if cat_m else "unknown"

    obj_m = re.search(r"object\s+(\w+):", source)
    if not obj_m:
        raise ValueError("Missing Scala object header")
    prog_id = obj_m.group(1)

    consts: List[FinalVal] = []
    for fm in re.finditer(r"^\s*final val\s+(\w+):\s*(\w+)\s*=\s*(.+)$", source, re.MULTILINE):
        consts.append(FinalVal(fm.group(1), fm.group(2), parse_expr_str(fm.group(3).strip())))

    def_m = re.search(
        r"def\s+(\w+)\(([^)]*)\):\s*(\w+)\s*=\s*\{\n(.*?)\n  \}",
        source,
        re.DOTALL,
    )
    if not def_m:
        raise ValueError(f"Could not parse def body in {prog_id}")
    fn_name = def_m.group(1)
    params_raw = def_m.group(2).strip()
    ret_ty = def_m.group(3).strip()
    body_block = def_m.group(4)

    params: List[Tuple[str, str]] = []
    if params_raw:
        for part in params_raw.split(","):
            pname, pty = [s.strip() for s in part.split(":")]
            params.append((pname, pty))

    lets: List[LetBinding] = []
    rem_lines: List[str] = []
    for line in body_block.splitlines():
        lm = re.match(r"^\s*val\s+(\w+):\s*(\w+)\s*=\s*(.+)$", line)
        if lm and not rem_lines:
            lets.append(LetBinding(lm.group(1), lm.group(2), parse_expr_str(lm.group(3).strip())))
        else:
            rem_lines.append(line)
    body_expr = parse_expr_str("\n".join(rem_lines).strip())

    test_calls: List[Tuple[Expr, ...]] = []
    call_pat = re.compile(rf"showVal\({re.escape(fn_name)}\((.+)\)\)\}}")
    for cm in call_pat.finditer(source):
        test_calls.append(parse_arg_list(cm.group(1)))

    return VLPProgram(
        prog_id=prog_id,
        category=category,
        func=VLPFunction(
            name=fn_name,
            params=tuple(params),
            ret_ty=ret_ty,
            consts=tuple(consts),
            lets=tuple(lets),
            body=body_expr,
        ),
        test_calls=tuple(test_calls),
    )
