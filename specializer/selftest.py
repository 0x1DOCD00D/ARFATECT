#!/usr/bin/env python3
"""selftest.py -- property test of the mix equation, of compression, of the
continuation form, of linking and of the binding-time prediction on random programs."""
import sys, os, random
sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)))
from refspec import *

def gen_int(r, depth, ivars, i):
    c = r.random()
    if depth <= 0 or c < 0.18: return Lit(r.choice([-2, -1, 0, 0, 1, 2, 3, 7]))
    if c < 0.40 and ivars: return Var(r.choice(ivars))
    if c < 0.58: return Op(r.choice(['+', '-', '*', '/', '%']), gen_int(r, depth - 1, ivars, i), gen_int(r, depth - 1, ivars, i))
    if c < 0.66:
        x = 'v%d' % r.randrange(1000)
        return Let(x, gen_int(r, depth - 1, ivars, i), gen_int(r, depth - 1, ivars + [x], i))
    if c < 0.76: return If(gen_bool(r, depth - 1, ivars, i), gen_int(r, depth - 1, ivars, i), gen_int(r, depth - 1, ivars, i))
    if c < 0.84:
        x = 'w%d' % r.randrange(1000)
        cases = [(PLit(0), gen_int(r, depth - 1, ivars, i)), (PLit(1), gen_int(r, depth - 1, ivars, i))]
        if r.random() < 0.7: cases.append((PVar(x), gen_int(r, depth - 1, ivars + [x], i)))
        return Match(gen_int(r, depth - 1, ivars, i), *cases)
    if c < 0.92 and i > 0:
        j = r.randrange(i)
        return Call('f%d' % j, gen_int(r, depth - 1, ivars, i), gen_int(r, depth - 1, ivars, i))
    if c < 0.96: return Hole('h1', gen_int(r, depth - 1, ivars, i))
    return Hole('h2', gen_int(r, depth - 1, ivars, i), gen_int(r, depth - 1, ivars, i))
def gen_bool(r, depth, ivars, i):
    c = r.random()
    if depth <= 0 or c < 0.1: return Lit(r.choice([True, False]))
    if c < 0.7: return Op(r.choice(['<', '<=', '==', '!=']), gen_int(r, depth - 1, ivars, i), gen_int(r, depth - 1, ivars, i))
    if c < 0.85: return Op(r.choice(['&&', '||']), gen_bool(r, depth - 1, ivars, i), gen_bool(r, depth - 1, ivars, i))
    return Op('!', gen_bool(r, depth - 1, ivars, i))
def gen_prog(r):
    # f0 is a structurally recursive loop whose step is random; f1..f3 call earlier functions
    step = gen_int(r, 2, ['n', 'a'], 0)
    defs = [Def('f0', [('n', 'I'), ('a', 'I')], 'I',
                If(Op('<=', Var('n'), Lit(0)), Var('a'), Call('f0', Op('-', Var('n'), Lit(1)), step)))]
    for i in range(1, 4):
        defs.append(Def('f%d' % i, [('x', 'I'), ('y', 'I')], 'I', gen_int(r, 3, ['x', 'y'], i)))
    return Program(defs, {'h1': (['I'], 'I'), 'h2': (['I', 'I'], 'I')}, 'f3')

ETA = {'h1': table([((k,), k * k - 3) for k in range(-2, 4)]), 'h2': lambda a, b: wrap(a * 3 - b)}
H1DEF = model_def('h1model', (['I'], 'I'), [((k,), k * k - 3) for k in range(-2, 4)])
H2DEF = Def('h2impl', [('a', 'I'), ('b', 'I')], 'I', Op('-', Op('*', Var('a'), Lit(3)), Var('b')))

def outcome(P, args, eta):
    try: return ('val', vkey(run(P, args, eta)))
    except Undef: return ('undef',)

def main(n_programs=3000, seed=20261213):
    r = random.Random(seed)
    stats = defaultdict(int)
    for k in range(n_programs):
        P = gen_prog(r)
        variants = [('open', P, ETA), ('linked', link(P, {'h1': H1DEF, 'h2': H2DEF}), {}),
                    ('half', link(P, {'h1': H1DEF}), ETA)]
        for label, Q, eta in variants:
            # linking preserves the meaning
            for x in (-1, 0, 2):
                assert outcome(Q, [x, 1], eta) == outcome(P, [x, 1], ETA), 'link'
            for st in (('x',), ('y',), ('x', 'y'), ()):
                for sx in (-1, 0, 2, 5):
                    sv = {'x': sx, 'y': 3 - sx}
                    static = {p: sv[p] for p in st}
                    try: R, m = mix(Q, static, budget=20000, max_variants=6)
                    except Budget: stats['budget'] += 1; continue
                    C = compress(R)
                    dparams = C.defs[C.main].params
                    try: K = cform_program(C)
                    except Budget: K = C; stats['cform-budget'] += 1
                    stats['size-residual'] += size(C.defs[C.main].body); stats['size-cform'] += size(K.defs[K.main].body)
                    div, res = bta(Q, [S if p in st else D for p in ('x', 'y')])
                    for dx in (-2, 0, 1, 4):
                        full = [sv[p] if p in st else dx for p in ('x', 'y')]
                        dyn = [dx for p in ('x', 'y') if p not in st]
                        o = outcome(Q, full, eta)
                        assert outcome(R, dyn, eta) == o, ('mix', show_prog(Q), static, dx)
                        assert outcome(C, dyn, eta) == o, ('compress', show_prog(Q), static, dx)
                        assert outcome(K, dyn, eta) == o, ('cform', show_prog(Q), static, dx)
                        stats['checked'] += 1; stats[o[0]] += 1
                    # binding-time prediction: a result predicted static is a literal or a stuck term
                    if res[Q.main] == S:
                        b = C.defs[C.main].body
                        assert not holes_of(b) and not dparams_used(b, dparams), ('bta', show_prog(Q), static)
                        stats['bta-static'] += 1
    print(dict(stats))

def dparams_used(e, dparams):
    names = {x for x, _ in dparams}
    k = e[0]
    if k == 'var': return e[1] in names
    if k in ('op', 'call', 'hole'): return any(dparams_used(a, dparams) for a in e[2])
    if k == 'let': return dparams_used(e[2], dparams) or dparams_used(e[3], dparams)
    if k == 'match': return dparams_used(e[1], dparams) or any(dparams_used(b, dparams) for _, b in e[2])
    return False

if __name__ == '__main__':
    main(int(sys.argv[1]) if len(sys.argv) > 1 else 3000)
