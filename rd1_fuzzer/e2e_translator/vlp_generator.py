"""Randomized generator of standalone, runnable Scala 3 VLP programs.

Generates pure value-level Scala 3 programs across five functional categories
(multi-type arithmetic/comparisons, floating-point pattern matching, cross-numeric
`Any` pattern matching, integer/string/boolean control suites, and nested
`if`/`match`/multi-step expression programs). No type-level or `compiletime`
constructs appear anywhere in the generated VLPs.
"""

from __future__ import annotations

import random
from typing import List, Tuple

from vlp_ast import (
    BinOp,
    ConstRefPat,
    Expr,
    FinalVal,
    IfExpr,
    LetBinding,
    Lit,
    LitPat,
    MatchCase,
    MatchExpr,
    UnOp,
    VLPFunction,
    VLPProgram,
    Var,
    WildcardPat,
)


INT_POOL = [-2147483648, -100, -7, -1, 0, 1, 2, 5, 31, 32, 65, 2147483647]
LONG_POOL = [-9223372036854775808, -10, -1, 0, 1, 2, 64, 65, 9223372036854775807]
DOUBLE_POOL = [-1.0, -0.0, 0.0, 0.5, 1.0, 2.0, 65.0]
FLOAT_POOL = [-1.0, -0.0, 0.0, 0.5, 1.0, 2.0]


def _rand_double_expr(rng: random.Random, v1: str, v2: str) -> Expr:
    op = rng.choice(["+", "-", "*", "/", "%", "min", "max"])
    lhs = Var(v1) if rng.random() < 0.7 else Lit(rng.choice(DOUBLE_POOL), "Double")
    rhs = Var(v2) if rng.random() < 0.7 else Lit(rng.choice(DOUBLE_POOL), "Double")
    return BinOp(op, lhs, rhs)


def _rand_float_expr(rng: random.Random, v1: str, v2: str) -> Expr:
    op = rng.choice(["+", "-", "*", "/", "%", "min", "max"])
    lhs = Var(v1) if rng.random() < 0.7 else Lit(rng.choice(FLOAT_POOL), "Float")
    rhs = Var(v2) if rng.random() < 0.7 else Lit(rng.choice(FLOAT_POOL), "Float")
    return BinOp(op, lhs, rhs)


def _gen_arith_cmp_vlp(idx: int, rng: random.Random) -> VLPProgram:
    """Category A: multi-step arithmetic, comparison, and equality VLPs."""
    pid = f"VLP_{idx:04d}"
    sub = idx % 5
    if sub in (0, 1):
        # Double multi-step arithmetic + equality / comparison
        t0 = _rand_double_expr(rng, "a", "b")
        t1 = _rand_double_expr(rng, "b", "a")
        if sub == 0:
            # Force realistic division/remainder/subtraction expressions + == or !=
            op1 = rng.choice(["/", "%", "-"])
            t0 = BinOp(op1, Var("a"), Var("b"))
            t1 = BinOp(op1, Var("a"), Var("b")) if rng.random() < 0.6 else BinOp("-", BinOp("/", Lit(1.0, "Double"), Var("b")), BinOp("/", Lit(1.0, "Double"), Var("b")))
            cmp_op = rng.choice(["==", "!="])
            body: Expr = BinOp(cmp_op, Var("t0"), Var("t1"))
            ret_ty = "Boolean"
        else:
            cmp_op = rng.choice(["<", "<=", ">", ">=", "==", "!="])
            body = IfExpr(
                BinOp(cmp_op, Var("t0"), Var("t1")),
                BinOp("+", Var("t0"), Lit(1.0, "Double")),
                BinOp("min", Var("t0"), Var("t1")),
            )
            ret_ty = "Double"
        calls = [
            (Lit(0.0, "Double"), Lit(0.0, "Double")),
            (Lit(-0.0, "Double"), Lit(0.0, "Double")),
            (Lit(rng.choice(DOUBLE_POOL), "Double"), Lit(rng.choice(DOUBLE_POOL), "Double")),
            (Lit(rng.choice(DOUBLE_POOL), "Double"), Lit(rng.choice(DOUBLE_POOL), "Double")),
        ]
        fn = VLPFunction(
            name="compute",
            params=(("a", "Double"), ("b", "Double")),
            ret_ty=ret_ty,
            consts=(),
            lets=(LetBinding("t0", "Double", t0), LetBinding("t1", "Double", t1)),
            body=body,
        )
    elif sub == 2:
        # Float multi-step arithmetic + == / !=
        op1 = rng.choice(["/", "%", "-"])
        t0 = BinOp(op1, Var("a"), Var("b"))
        t1 = BinOp(op1, Var("a"), Var("b"))
        cmp_op = rng.choice(["==", "!=", "<", "<="])
        calls = [
            (Lit(0.0, "Float"), Lit(0.0, "Float")),
            (Lit(-0.0, "Float"), Lit(0.0, "Float")),
            (Lit(rng.choice(FLOAT_POOL), "Float"), Lit(rng.choice(FLOAT_POOL), "Float")),
            (Lit(1.0, "Float"), Lit(0.0, "Float")),
        ]
        fn = VLPFunction(
            name="compute",
            params=(("a", "Float"), ("b", "Float")),
            ret_ty="Boolean",
            consts=(),
            lets=(LetBinding("t0", "Float", t0), LetBinding("t1", "Float", t1)),
            body=BinOp(cmp_op, Var("t0"), Var("t1")),
        )
    elif sub == 3:
        # Int arithmetic + bitwise + shifts (non-zero divisors)
        op1 = rng.choice(["+", "-", "*", "&", "|", "^", "<<", ">>", ">>>", "min", "max"])
        op2 = rng.choice(["+", "-", "min", "max"])
        t0 = BinOp(op1, Var("a"), Var("b"))
        t1 = UnOp("abs", Var("a")) if rng.random() < 0.5 else UnOp("-", Var("a"))
        body = IfExpr(BinOp("<=", Var("t0"), Var("t1")), BinOp(op2, Var("t0"), Lit(1, "Int")), Var("t1"))
        calls = [
            (Lit(rng.choice(INT_POOL), "Int"), Lit(rng.choice(INT_POOL), "Int"))
            for _ in range(4)
        ]
        fn = VLPFunction(
            name="compute",
            params=(("a", "Int"), ("b", "Int")),
            ret_ty="Int",
            consts=(),
            lets=(LetBinding("t0", "Int", t0), LetBinding("t1", "Int", t1)),
            body=body,
        )
    else:
        # Long arithmetic + shifts + comparisons
        op1 = rng.choice(["+", "-", "*", "<<", ">>", ">>>", "min", "max"])
        t0 = BinOp(op1, Var("a"), Var("b"))
        t1 = BinOp("+", Var("t0"), Lit(1, "Long"))
        body = IfExpr(BinOp("<", Var("t0"), Var("t1")), Var("t0"), Var("t1"))
        calls = [
            (Lit(rng.choice(LONG_POOL), "Long"), Lit(rng.choice(LONG_POOL), "Long"))
            for _ in range(4)
        ]
        fn = VLPFunction(
            name="compute",
            params=(("a", "Long"), ("b", "Long")),
            ret_ty="Long",
            consts=(),
            lets=(LetBinding("t0", "Long", t0), LetBinding("t1", "Long", t1)),
            body=body,
        )
    return VLPProgram(pid, "arith_cmp", fn, tuple(calls))


def _gen_match_float_vlp(idx: int, rng: random.Random) -> VLPProgram:
    """Category B: Double and Float value-level pattern-matching VLPs."""
    pid = f"VLP_{idx:04d}"
    r0, r1, r2, r3 = rng.randint(1, 20), rng.randint(21, 40), rng.randint(41, 60), rng.randint(61, 80)
    variant = idx % 4
    if variant == 0:
        # Double signed-zero match
        body = MatchExpr(
            Var("x"),
            (
                MatchCase(LitPat(Lit(-0.0, "Double")), Lit(r0, "Int")),
                MatchCase(LitPat(Lit(0.0, "Double")), Lit(r1, "Int")),
                MatchCase(LitPat(Lit(1.0, "Double")), Lit(r2, "Int")),
                MatchCase(WildcardPat(), Lit(r3, "Int")),
            ),
        )
        calls = [
            (Lit(0.0, "Double"),),
            (Lit(-0.0, "Double"),),
            (Lit(1.0, "Double"),),
            (Lit(rng.choice([-1.0, 0.5, 2.0]), "Double"),),
        ]
        fn = VLPFunction("compute", (("x", "Double"),), "Int", (), (), body)
    elif variant == 1:
        # Float signed-zero match
        body = MatchExpr(
            Var("x"),
            (
                MatchCase(LitPat(Lit(-0.0, "Float")), Lit(r0, "Int")),
                MatchCase(LitPat(Lit(0.0, "Float")), Lit(r1, "Int")),
                MatchCase(LitPat(Lit(1.0, "Float")), Lit(r2, "Int")),
                MatchCase(WildcardPat(), Lit(r3, "Int")),
            ),
        )
        calls = [
            (Lit(0.0, "Float"),),
            (Lit(-0.0, "Float"),),
            (Lit(1.0, "Float"),),
            (Lit(2.0, "Float"),),
        ]
        fn = VLPFunction("compute", (("x", "Float"),), "Int", (), (), body)
    elif variant == 2:
        # Double match with final val NaN constant (uppercase stable identifier per SLS §8.1.5)
        nan_expr = BinOp("/", Lit(0.0, "Double"), Lit(0.0, "Double"))
        fv = FinalVal("CNaN", "Double", nan_expr)
        body = MatchExpr(
            Var("x"),
            (
                MatchCase(ConstRefPat("CNaN"), Lit(r0, "Int")),
                MatchCase(LitPat(Lit(0.0, "Double")), Lit(r1, "Int")),
                MatchCase(WildcardPat(), Lit(r2, "Int")),
            ),
        )
        calls = [
            (Var("CNaN"),),
            (BinOp("/", Lit(0.0, "Double"), Lit(0.0, "Double")),),
            (Lit(0.0, "Double"),),
            (Lit(1.0, "Double"),),
        ]
        fn = VLPFunction("compute", (("x", "Double"),), "Int", (fv,), (), body)
    else:
        # Float match with final val NaN constant (uppercase stable identifier per SLS §8.1.5)
        nan_expr = BinOp("/", Lit(0.0, "Float"), Lit(0.0, "Float"))
        fv = FinalVal("CNaNF", "Float", nan_expr)
        body = MatchExpr(
            Var("x"),
            (
                MatchCase(ConstRefPat("CNaNF"), Lit(r0, "Int")),
                MatchCase(LitPat(Lit(-0.0, "Float")), Lit(r1, "Int")),
                MatchCase(WildcardPat(), Lit(r2, "Int")),
            ),
        )
        calls = [
            (Var("CNaNF"),),
            (Lit(0.0, "Float"),),
            (Lit(-0.0, "Float"),),
            (Lit(2.0, "Float"),),
        ]
        fn = VLPFunction("compute", (("x", "Float"),), "Int", (fv,), (), body)
    return VLPProgram(pid, "match_float", fn, tuple(calls))


def _gen_match_cross_numeric_vlp(idx: int, rng: random.Random) -> VLPProgram:
    """Category C: Any-typed value-level pattern matching over cross-numeric literals."""
    pid = f"VLP_{idx:04d}"
    r0, r1, r2, r3, r4 = (
        rng.randint(1, 15),
        rng.randint(16, 30),
        rng.randint(31, 45),
        rng.randint(46, 60),
        rng.randint(61, 75),
    )
    variant = idx % 3
    if variant == 0:
        cases = (
            MatchCase(LitPat(Lit(1, "Int")), Lit(r0, "Int")),
            MatchCase(LitPat(Lit(1, "Long")), Lit(r1, "Int")),
            MatchCase(LitPat(Lit(1.0, "Double")), Lit(r2, "Int")),
            MatchCase(WildcardPat(), Lit(r3, "Int")),
        )
        calls = [
            (Lit(1, "Int"),),
            (Lit(1, "Long"),),
            (Lit(1.0, "Double"),),
            (Lit(2, "Int"),),
        ]
    elif variant == 1:
        cases = (
            MatchCase(LitPat(Lit("A", "Char")), Lit(r0, "Int")),
            MatchCase(LitPat(Lit(65, "Int")), Lit(r1, "Int")),
            MatchCase(LitPat(Lit(65, "Long")), Lit(r2, "Int")),
            MatchCase(WildcardPat(), Lit(r3, "Int")),
        )
        calls = [
            (Lit("A", "Char"),),
            (Lit(65, "Int"),),
            (Lit(65, "Long"),),
            (Lit("z", "String"),),
        ]
    else:
        cases = (
            MatchCase(LitPat(Lit(0, "Int")), Lit(r0, "Int")),
            MatchCase(LitPat(Lit(-0.0, "Double")), Lit(r1, "Int")),
            MatchCase(LitPat(Lit(0.0, "Float")), Lit(r2, "Int")),
            MatchCase(LitPat(Lit("0", "String")), Lit(r3, "Int")),
            MatchCase(WildcardPat(), Lit(r4, "Int")),
        )
        calls = [
            (Lit(0, "Int"),),
            (Lit(-0.0, "Double"),),
            (Lit(0.0, "Float"),),
            (Lit("0", "String"),),
        ]
    fn = VLPFunction("compute", (("x", "Any"),), "Int", (), (), MatchExpr(Var("x"), cases))
    return VLPProgram(pid, "match_cross_numeric", fn, tuple(calls))


def _gen_match_int_str_bool_vlp(idx: int, rng: random.Random) -> VLPProgram:
    """Category D: Pure Int/String/Boolean match + if/else control group."""
    pid = f"VLP_{idx:04d}"
    variant = idx % 3
    if variant == 0:
        k1, k2, k3 = rng.sample([-5, -1, 0, 1, 2, 3, 7, 10], 3)
        body = MatchExpr(
            Var("x"),
            (
                MatchCase(LitPat(Lit(k1, "Int")), BinOp("+", Var("x"), Lit(10, "Int"))),
                MatchCase(LitPat(Lit(k2, "Int")), BinOp("*", Var("x"), Lit(2, "Int"))),
                MatchCase(LitPat(Lit(k3, "Int")), Lit(99, "Int")),
                MatchCase(WildcardPat(), BinOp("-", Var("x"), Lit(1, "Int"))),
            ),
        )
        calls = [(Lit(k1, "Int"),), (Lit(k2, "Int"),), (Lit(k3, "Int"),), (Lit(42, "Int"),)]
        fn = VLPFunction("compute", (("x", "Int"),), "Int", (), (), body)
    elif variant == 1:
        body = MatchExpr(
            Var("s"),
            (
                MatchCase(LitPat(Lit("alpha", "String")), Lit(1, "Int")),
                MatchCase(LitPat(Lit("beta", "String")), Lit(2, "Int")),
                MatchCase(LitPat(Lit("", "String")), Lit(0, "Int")),
                MatchCase(WildcardPat(), Lit(-1, "Int")),
            ),
        )
        calls = [
            (Lit("alpha", "String"),),
            (Lit("beta", "String"),),
            (Lit("", "String"),),
            (Lit("gamma", "String"),),
        ]
        fn = VLPFunction("compute", (("s", "String"),), "Int", (), (), body)
    else:
        body = MatchExpr(
            Var("b"),
            (
                MatchCase(LitPat(Lit(True, "Boolean")), Lit("yes", "String")),
                MatchCase(LitPat(Lit(False, "Boolean")), Lit("no", "String")),
            ),
        )
        calls = [
            (Lit(True, "Boolean"),),
            (Lit(False, "Boolean"),),
            (BinOp("&&", Lit(True, "Boolean"), Lit(False, "Boolean")),),
            (UnOp("!", Lit(False, "Boolean")),),
        ]
        fn = VLPFunction("compute", (("b", "Boolean"),), "String", (), (), body)
    return VLPProgram(pid, "match_int_str_bool", fn, tuple(calls))


def _gen_nested_expr_vlp(idx: int, rng: random.Random) -> VLPProgram:
    """Category E: Nested val-chains combining arithmetic, if/else, ==, and match."""
    pid = f"VLP_{idx:04d}"
    if idx % 2 == 0:
        # Compute double quotient/product in val, branch via if/==, then match result
        t0 = BinOp("/", Var("a"), Var("b"))
        t1 = BinOp("==", Var("t0"), Var("t0"))
        body = IfExpr(
            Var("t1"),
            MatchExpr(
                Var("t0"),
                (
                    MatchCase(LitPat(Lit(-0.0, "Double")), Lit(101, "Int")),
                    MatchCase(LitPat(Lit(0.0, "Double")), Lit(102, "Int")),
                    MatchCase(WildcardPat(), Lit(103, "Int")),
                ),
            ),
            Lit(999, "Int"),
        )
        calls = [
            (Lit(0.0, "Double"), Lit(0.0, "Double")),
            (Lit(0.0, "Double"), Lit(-1.0, "Double")),
            (Lit(0.0, "Double"), Lit(1.0, "Double")),
            (Lit(2.0, "Double"), Lit(1.0, "Double")),
        ]
        fn = VLPFunction(
            "compute",
            (("a", "Double"), ("b", "Double")),
            "Int",
            (),
            (LetBinding("t0", "Double", t0), LetBinding("t1", "Boolean", t1)),
            body,
        )
    else:
        # Nested Int/Boolean computation with match inside if
        t0 = BinOp("+", Var("a"), Var("b"))
        t1 = BinOp("*", Var("a"), Lit(2, "Int"))
        body = IfExpr(
            BinOp("<", Var("t0"), Var("t1")),
            MatchExpr(
                Var("t0"),
                (
                    MatchCase(LitPat(Lit(0, "Int")), Lit(10, "Int")),
                    MatchCase(LitPat(Lit(1, "Int")), Lit(20, "Int")),
                    MatchCase(WildcardPat(), Var("t1")),
                ),
            ),
            BinOp("-", Var("t0"), Var("t1")),
        )
        calls = [
            (Lit(rng.randint(-5, 5), "Int"), Lit(rng.randint(-5, 5), "Int"))
            for _ in range(4)
        ]
        fn = VLPFunction(
            "compute",
            (("a", "Int"), ("b", "Int")),
            "Int",
            (),
            (LetBinding("t0", "Int", t0), LetBinding("t1", "Int", t1)),
            body,
        )
    return VLPProgram(pid, "nested_expr_stress", fn, tuple(calls))


def generate_vlp_corpus(n_programs: int = 200, seed: int = 42) -> List[VLPProgram]:
    """Generate a deterministic corpus of standalone Scala 3 VLP programs."""
    rng = random.Random(seed)
    progs: List[VLPProgram] = []
    # Distribution for n_programs=200: 50 A, 45 B, 45 C, 40 D, 20 E
    n_a = int(n_programs * 0.25)
    n_b = int(n_programs * 0.225)
    n_c = int(n_programs * 0.225)
    n_d = int(n_programs * 0.20)
    n_e = n_programs - (n_a + n_b + n_c + n_d)

    idx = 1
    for _ in range(n_a):
        progs.append(_gen_arith_cmp_vlp(idx, rng))
        idx += 1
    for _ in range(n_b):
        progs.append(_gen_match_float_vlp(idx, rng))
        idx += 1
    for _ in range(n_c):
        progs.append(_gen_match_cross_numeric_vlp(idx, rng))
        idx += 1
    for _ in range(n_d):
        progs.append(_gen_match_int_str_bool_vlp(idx, rng))
        idx += 1
    for _ in range(n_e):
        progs.append(_gen_nested_expr_vlp(idx, rng))
        idx += 1
    return progs
