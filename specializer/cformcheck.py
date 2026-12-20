#!/usr/bin/env python3
"""cformcheck.py -- checks the syntactic claims about the continuation form (Theorem "continuation
form", parts (b) and (c)) on the residual programs of the property test, and reports the size
of the form in the cases in which its normalization exceeded the budget."""
import sys, os, random
sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)))
from refspec import *
from selftest import gen_prog, ETA, H1DEF, H2DEF

def is_atom(e):
    k = e[0]
    if k in ('lit', 'var'): return True
    if k == 'op': return all(is_atom(a) for a in e[2])
    return False

def in_T(e):
    """T ::= A | let r = ?h(A..) in T | let r = g(A..) in T | let x = A in T | match A {p => T; ...}"""
    while True:
        if is_atom(e): return True
        k = e[0]
        if k == 'let':
            b = e[2]
            if b[0] in ('hole', 'call'):
                if not all(is_atom(a) for a in b[2]): return False
            elif not is_atom(b): return False
            e = e[3]; continue
        if k == 'match':
            return is_atom(e[1]) and all(in_T(b) for _, b in e[2])
        return False

def main(n_programs=3000, seed=20261213):
    r = random.Random(seed)
    stats = defaultdict(int)
    over = []
    for k in range(n_programs):
        P = gen_prog(r)
        variants = [('open', P, ETA), ('linked', link(P, {'h1': H1DEF, 'h2': H2DEF}), {}),
                    ('half', link(P, {'h1': H1DEF}), ETA)]
        for label, Q, eta in variants:
            for st in (('x',), ('y',), ('x', 'y'), ()):
                for sx in (-1, 0, 2, 5):
                    sv = {'x': sx, 'y': 3 - sx}
                    static = {p: sv[p] for p in st}
                    try: R, m = mix(Q, static, budget=20000, max_variants=6)
                    except Budget: stats['mix-budget'] += 1; continue
                    C = compress(R)
                    body = C.defs[C.main].body
                    stats['specializations'] += 1
                    if size(body) > 4000:          # do not build forms that are certain to be huge
                        stats['skipped-large'] += 1; continue
                    e1 = cform(body)
                    stats['cf-in-T'] += 1 if in_T(e1) else 0
                    stats['cf-not-in-T'] += 0 if in_T(e1) else 1
                    callfree = len(C.defs) == 1
                    try: K = cform_program(C)
                    except Budget:
                        stats['cform-budget'] += 1
                        over.append((size(body), size(e1), len(C.defs)))
                        continue
                    kb = K.defs[K.main].body
                    if callfree:
                        stats['callfree'] += 1
                        stats['callfree-normalized-in-T'] += 1 if in_T(kb) else 0
                    else:
                        stats['with-residual-functions'] += 1
                        stats['with-functions-normalized-in-T'] += 1 if in_T(kb) else 0
                    if size(kb) > size(body): stats['grew'] += 1
                    elif size(kb) < size(body): stats['shrank'] += 1
                    else: stats['same-size'] += 1
                    stats['max-growth-x100'] = max(stats['max-growth-x100'], size(kb) * 100 // max(1, size(body)))
    print(dict(stats))
    print('budget cases (size of residual, size of the form before folding, number of residual functions):')
    for t in sorted(over): print('  ', t)

if __name__ == '__main__':
    main(int(sys.argv[1]) if len(sys.argv) > 1 else 3000)
