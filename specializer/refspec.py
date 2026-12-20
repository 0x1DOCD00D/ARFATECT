#!/usr/bin/env python3
"""refspec.py -- reference implementation that accompanies the manuscript.

One first-order language of recursion equations with holes is used for the
value level (VL) and, through the encoding of values as singleton types, for
the type level (TL).  The file provides: a call-by-value evaluator that records
the execution trace, linking of holes, a binding-time analysis, an online
polyvariant program specializer (mix), transition compression, the
continuation (hole-sequential) form, The Trick, and emitters for Scala 3.
"""
import sys
from collections import defaultdict
sys.setrecursionlimit(100000)

# ----------------------------------------------------------------- syntax
def Lit(v): return ('lit', v)
def Var(x): return ('var', x)
def Op(o, *a): return ('op', o, tuple(a))
def Call(f, *a): return ('call', f, tuple(a))
def Hole(h, *a): return ('hole', h, tuple(a))
def Let(x, e1, e2): return ('let', x, e1, e2)
def Match(e, *cases): return ('match', e, tuple(cases))
def PLit(v): return ('plit', v)
def PVar(x): return ('pvar', x)
PNil = ('plit', ())
def PCons(p, q): return ('pcons', p, q)
def PTup(*ps):
    r = PNil
    for p in reversed(ps): r = PCons(p, r)
    return r
def If(c, a, b): return Match(c, (PLit(True), a), (PLit(False), b))

class Def:
    def __init__(self, name, params, ret, body):
        self.name, self.params, self.ret, self.body = name, list(params), ret, body
class Program:
    def __init__(self, defs, holes, main):
        self.defs = {d.name: d for d in defs}     # name -> Def
        self.holes = dict(holes)                  # name -> ([param sorts], ret sort)
        self.main = main

class Undef(Exception): pass      # the computation has no value
class Budget(Exception): pass     # the specializer exhausted its budget

# ----------------------------------------------------------------- values
def wrap(n):
    n &= 0xFFFFFFFF
    return n - (1 << 32) if n >= (1 << 31) else n
def vkey(v):                      # type-aware key: True and 1 are different values
    if isinstance(v, tuple): return ('L',) + tuple(vkey(x) for x in v)
    return (type(v).__name__, v)
def same(a, b): return vkey(a) == vkey(b)
def isint(v): return type(v) is int
def delta(o, a):
    """The meaning of the base operators; raises Undef where an operator has no value."""
    try:
        if o in ('+', '-', '*', '/', '%', '<', '<=', '>', '>='):
            x, y = a
            if not (isint(x) and isint(y)): raise Undef(o)
            if o == '+': return wrap(x + y)
            if o == '-': return wrap(x - y)
            if o == '*': return wrap(x * y)
            if o in ('/', '%'):
                if y == 0: raise Undef('division by zero')
                q = abs(x) // abs(y)
                if (x < 0) != (y < 0): q = -q
                return wrap(q) if o == '/' else wrap(x - y * q)
            return {'<': x < y, '<=': x <= y, '>': x > y, '>=': x >= y}[o]
        if o == '==': return same(a[0], a[1])
        if o == '!=': return not same(a[0], a[1])
        if o == '&&': return a[0] and a[1]
        if o == '||': return a[0] or a[1]
        if o == '!': return not a[0]
        if o == 'cons':
            if not isinstance(a[1], tuple): raise Undef('cons')
            return (a[0],) + a[1]
    except (ValueError, IndexError): pass
    raise Undef(o)

def pmatch(p, v):
    """Match value v against pattern p; a substitution (dict) or None."""
    if p[0] == 'pvar': return {p[1]: v}
    if p[0] == 'plit': return {} if same(p[1], v) else None
    if p[0] == 'pcons':
        if not (isinstance(v, tuple) and len(v) > 0): return None
        a = pmatch(p[1], v[0])
        if a is None: return None
        b = pmatch(p[2], v[1:])
        if b is None: return None
        a.update(b); return a

# ----------------------------------------------------------------- evaluator (Figure "semantics")
def ev(P, e, env, eta, tr=None):
    k = e[0]
    if k == 'lit': return e[1]
    if k == 'var': return env[e[1]]
    if k == 'op': return delta(e[1], [ev(P, a, env, eta, tr) for a in e[2]])
    if k == 'let':
        v = ev(P, e[2], env, eta, tr)
        return ev(P, e[3], {**env, e[1]: v}, eta, tr)
    if k == 'match':
        v = ev(P, e[1], env, eta, tr)
        for (p, b) in e[2]:
            th = pmatch(p, v)
            if th is not None: return ev(P, b, {**env, **th}, eta, tr)
        raise Undef('no case matches ' + show_val(v))
    if k == 'call':
        args = [ev(P, a, env, eta, tr) for a in e[2]]
        d = P.defs[e[1]]
        r = ev(P, d.body, dict(zip([x for x, _ in d.params], args)), eta, tr)
        if tr is not None: tr.append(('code', e[1], tuple(args), r))
        return r
    if k == 'hole':
        args = [ev(P, a, env, eta, tr) for a in e[2]]
        if e[1] not in eta: raise Undef('unbound hole ' + e[1])
        r = eta[e[1]](*args)
        if tr is not None: tr.append(('env', e[1], tuple(args), r))
        return r
    raise ValueError(k)

def run(P, args, eta, tr=None):
    d = P.defs[P.main]
    return ev(P, d.body, dict(zip([x for x, _ in d.params], args)), eta, tr)

def table(entries):
    """A finite recorded model as a partial function (undefined outside its domain)."""
    def g(*args):
        for k, v in entries:
            if same(tuple(k), tuple(args)): return v
        raise Undef('unmodeled point')
    return g

# ----------------------------------------------------------------- linking (bind)
def subst_holes(e, names):
    k = e[0]
    if k in ('lit', 'var'): return e
    if k == 'op': return ('op', e[1], tuple(subst_holes(a, names) for a in e[2]))
    if k == 'call': return ('call', e[1], tuple(subst_holes(a, names) for a in e[2]))
    if k == 'hole':
        args = tuple(subst_holes(a, names) for a in e[2])
        return ('call', names[e[1]], args) if e[1] in names else ('hole', e[1], args)
    if k == 'let': return ('let', e[1], subst_holes(e[2], names), subst_holes(e[3], names))
    if k == 'match': return ('match', subst_holes(e[1], names), tuple((p, subst_holes(b, names)) for p, b in e[2]))

def link(P, bindings):
    """bind(P, B): every hole in dom(B) becomes a call to the definition B supplies."""
    names = {h: d.name for h, d in bindings.items()}
    defs = [Def(d.name, d.params, d.ret, subst_holes(d.body, names)) for d in P.defs.values()]
    defs += [Def(d.name, d.params, d.ret, subst_holes(d.body, names)) for d in bindings.values()]
    holes = {h: s for h, s in P.holes.items() if h not in bindings}
    return Program(defs, holes, P.main)

def model_def(name, sig, entries):
    """A recorded model as a definition: a match without a default case."""
    ps = [('k%d' % i, s) for i, s in enumerate(sig[0])]
    if len(ps) == 1:
        return Def(name, ps, sig[1], Match(Var('k0'), *[(PLit(k[0]), Lit(v)) for k, v in entries]))
    scrut = Lit(())
    for x, _ in reversed(ps): scrut = Op('cons', Var(x), scrut)
    return Def(name, ps, sig[1], Match(scrut, *[(PLit(tuple(k)), Lit(v)) for k, v in entries]))

# ----------------------------------------------------------------- binding-time analysis
S, D = 'S', 'D'
def lub(*bs): return D if D in bs else S
def pvars(p):
    if p[0] == 'pvar': return [p[1]]
    if p[0] == 'pcons': return pvars(p[1]) + pvars(p[2])
    return []

def bta(P, main_div, log=None):
    """Monovariant binding-time analysis.  div[f] = binding times of f's parameters,
    res[f] = binding time of f's result.  Holes that are still open are dynamic."""
    div = {f: [S] * len(d.params) for f, d in P.defs.items()}
    res = {f: S for f in P.defs}
    div[P.main] = list(main_div)
    def be(e, tau, f):
        k = e[0]
        if k == 'lit': return S
        if k == 'var': return tau[e[1]]
        if k == 'op': return lub(*[be(a, tau, f) for a in e[2]])
        if k == 'hole':
            for a in e[2]: be(a, tau, f)
            return D
        if k == 'let':
            b = be(e[2], tau, f)                    # strict let: a dynamic binding makes the let dynamic
            return lub(b, be(e[3], {**tau, e[1]: b}, f))
        if k == 'match':
            b0 = be(e[1], tau, f)
            return lub(b0, *[be(b, {**tau, **{x: b0 for x in pvars(p)}}, f) for p, b in e[2]])
        if k == 'call':
            bs = [be(a, tau, f) for a in e[2]]
            g = e[1]
            for i, b in enumerate(bs):
                if lub(div[g][i], b) != div[g][i]: div[g][i] = D; changed[0] = True
            return lub(res[g], *bs)
    it = 0
    while True:
        changed = [False]; it += 1
        for f, d in P.defs.items():
            tau = {x: div[f][i] for i, (x, _) in enumerate(d.params)}
            b = be(d.body, tau, f)
            if b != res[f]: res[f] = b; changed[0] = True
        if log is not None: log.append((it, {f: ''.join(div[f]) for f in div}, dict(res)))
        if not changed[0]: return div, res

# ----------------------------------------------------------------- the specializer (mix)
def trivial(e): return e[0] in ('lit', 'var')

class Mix:
    def __init__(self, P, budget=200000, max_variants=16):
        self.P, self.budget, self.max_variants = P, budget, max_variants
        self.names, self.pending, self.out, self.log = {}, [], {}, []
        self.count, self.steps = 0, 0
        self.variants, self.general = defaultdict(set), set()
    def fresh(self, x):
        self.count += 1
        return '%s_%d' % (x.split('_')[0], self.count)
    def point(self, f, statics):
        """The specialized program point (f, vs): its residual name; new points become pending."""
        key = (f, tuple((i, vkey(v)) for i, v in statics))
        if key not in self.names:
            self.names[key] = '%s_%d' % (f, len(self.variants[f]))
            self.variants[f].add(key)
            self.pending.append((f, statics, self.names[key]))
            self.log.append(('pending+', self.names[key], f, statics))
        return self.names[key]
    def specialize(self, f, static_args):
        """static_args: dict parameter name -> value.  Returns the residual program."""
        d = self.P.defs[f]
        statics = tuple((i, static_args[x]) for i, (x, _) in enumerate(d.params) if x in static_args)
        main = self.point(f, statics)
        while self.pending:
            g, st, name = self.pending.pop(0)
            self.log.append(('mark', name, g, st))
            dg = self.P.defs[g]; stv = dict(st)
            sig, params = {}, []
            for i, (x, s) in enumerate(dg.params):
                if i in stv: sig[x] = Lit(stv[i])
                else: sig[x] = Var(x); params.append((x, s))
            self.out[name] = Def(name, params, dg.ret, self.reduce(dg.body, sig, False))
            self.log.append(('emit', name, show_def(self.out[name])))
        return Program(list(self.out.values()), self.P.holes, main)
    def reduce(self, e, sig, dyn):
        """Residual expression for e.  sig maps variables to literals or residual
        variables; dyn tells whether e lies in a branch of a dynamic match."""
        self.steps += 1
        if self.steps > self.budget: raise Budget()
        k = e[0]
        if k == 'lit': return e
        if k == 'var': return sig[e[1]]
        if k == 'op':
            rs = [self.reduce(a, sig, dyn) for a in e[2]]
            if all(r[0] == 'lit' for r in rs):
                try: return Lit(delta(e[1], [r[1] for r in rs]))
                except Undef: pass                 # an undefined operation stays in the residual
            return ('op', e[1], tuple(rs))
        if k == 'hole':
            return ('hole', e[1], tuple(self.reduce(a, sig, dyn) for a in e[2]))
        if k == 'let':
            r1 = self.reduce(e[2], sig, dyn)
            if trivial(r1): return self.reduce(e[3], {**sig, e[1]: r1}, dyn)
            x = self.fresh(e[1])
            return ('let', x, r1, self.reduce(e[3], {**sig, e[1]: Var(x)}, dyn))
        if k == 'match':
            r0 = self.reduce(e[1], sig, dyn)
            if r0[0] == 'lit':                     # static match: choose the case now
                for (p, b) in e[2]:
                    th = pmatch(p, r0[1])
                    if th is not None:
                        return self.reduce(b, {**sig, **{x: Lit(v) for x, v in th.items()}}, dyn)
                return ('match', r0, ())           # no case matches: a stuck residual
            cases = []                             # dynamic match: residualize every case
            for (p, b) in e[2]:
                ren = {x: self.fresh(x) for x in pvars(p)}
                cases.append((rename_pat(p, ren), self.reduce(b, {**sig, **{x: Var(y) for x, y in ren.items()}}, True)))
            return ('match', r0, tuple(cases))
        if k == 'call':
            f = e[1]; d = self.P.defs[f]
            rs = [self.reduce(a, sig, dyn) for a in e[2]]
            if dyn:                                # under dynamic control: a specialized program point
                if f in self.general or len(self.variants[f]) >= self.max_variants:
                    self.general.add(f); statics = ()          # generalization: lift every argument
                else:
                    statics = tuple((i, r[1]) for i, r in enumerate(rs) if r[0] == 'lit')
                name = self.point(f, statics)
                st = dict(statics)
                return ('call', name, tuple(r for i, r in enumerate(rs) if i not in st))
            sig2, lets = {}, []                    # otherwise: unfold, with let-insertion
            for (x, _), r in zip(d.params, rs):
                if trivial(r): sig2[x] = r
                else:
                    y = self.fresh(x); lets.append((y, r)); sig2[x] = Var(y)
            body = self.reduce(d.body, sig2, dyn)
            for y, r in reversed(lets): body = ('let', y, r, body)
            return body
        raise ValueError(k)

def rename_pat(p, ren):
    if p[0] == 'pvar': return ('pvar', ren[p[1]])
    if p[0] == 'pcons': return ('pcons', rename_pat(p[1], ren), rename_pat(p[2], ren))
    return p

def mix(P, static_args, **kw):
    m = Mix(P, **kw)
    R = m.specialize(P.main, static_args)
    return R, m

# ----------------------------------------------------------------- substitution, free names
def subst(e, s):
    """Capture is impossible here: bound names are globally fresh, values in s are trivial."""
    k = e[0]
    if k == 'lit': return e
    if k == 'var': return s.get(e[1], e)
    if k in ('op', 'call', 'hole'): return (k, e[1], tuple(subst(a, s) for a in e[2]))
    if k == 'let':
        s2 = {x: v for x, v in s.items() if x != e[1]}
        return ('let', e[1], subst(e[2], s), subst(e[3], s2))
    if k == 'match':
        cs = []
        for p, b in e[2]:
            bound = set(pvars(p))
            cs.append((p, subst(b, {x: v for x, v in s.items() if x not in bound})))
        return ('match', subst(e[1], s), tuple(cs))

def holes_of(e, acc=None):
    acc = set() if acc is None else acc
    k = e[0]
    if k == 'hole': acc.add(e[1])
    if k in ('op', 'call', 'hole'):
        for a in e[2]: holes_of(a, acc)
    elif k == 'let': holes_of(e[2], acc); holes_of(e[3], acc)
    elif k == 'match':
        holes_of(e[1], acc)
        for _, b in e[2]: holes_of(b, acc)
    return acc
def calls_of(e, acc=None):
    acc = set() if acc is None else acc
    k = e[0]
    if k == 'call': acc.add(e[1])
    if k in ('op', 'call', 'hole'):
        for a in e[2]: calls_of(a, acc)
    elif k == 'let': calls_of(e[2], acc); calls_of(e[3], acc)
    elif k == 'match':
        calls_of(e[1], acc)
        for _, b in e[2]: calls_of(b, acc)
    return acc
def size(e):
    k = e[0]
    if k in ('lit', 'var'): return 1
    if k in ('op', 'call', 'hole'): return 1 + sum(size(a) for a in e[2])
    if k == 'let': return 1 + size(e[2]) + size(e[3])
    if k == 'match': return 1 + size(e[1]) + sum(size(b) for _, b in e[2])

def closure(P, root):
    """Names of the definitions and holes reachable from definition root."""
    seen, holes, todo = set(), set(), [root]
    while todo:
        f = todo.pop()
        if f in seen: continue
        seen.add(f)
        holes |= holes_of(P.defs[f].body)
        todo += list(calls_of(P.defs[f].body))
    return seen, holes

# ----------------------------------------------------------------- transition compression
class Fresh:
    n = 0
    @classmethod
    def name(cls, x):
        cls.n += 1
        return '%s_c%d' % (x.split('_')[0], cls.n)

def alpha(e, ren):
    k = e[0]
    if k == 'lit': return e
    if k == 'var': return Var(ren.get(e[1], e[1]))
    if k in ('op', 'call', 'hole'): return (k, e[1], tuple(alpha(a, ren) for a in e[2]))
    if k == 'let':
        y = Fresh.name(e[1])
        return ('let', y, alpha(e[2], ren), alpha(e[3], {**ren, e[1]: y}))
    if k == 'match':
        cs = []
        for p, b in e[2]:
            r2 = {x: Fresh.name(x) for x in pvars(p)}
            cs.append((rename_pat(p, r2), alpha(b, {**ren, **r2})))
        return ('match', alpha(e[1], ren), tuple(cs))

def compress(R):
    """Unfold every call to a residual function that is not recursive (Definition 4.5 of the
    textbook, adapted): g(r1..rn) becomes let x1 = r1 in ... body_g."""
    rec = set()
    for f in R.defs:
        seen, todo = set(), list(calls_of(R.defs[f].body))
        while todo:
            g = todo.pop()
            if g in seen: continue
            seen.add(g); todo += list(calls_of(R.defs[g].body))
        if f in seen: rec.add(f)
    def inl(e):
        k = e[0]
        if k in ('lit', 'var'): return e
        if k in ('op', 'hole'): return (k, e[1], tuple(inl(a) for a in e[2]))
        if k == 'let': return ('let', e[1], inl(e[2]), inl(e[3]))
        if k == 'match': return ('match', inl(e[1]), tuple((p, inl(b)) for p, b in e[2]))
        if k == 'call':
            args = [inl(a) for a in e[2]]
            if e[1] in rec: return ('call', e[1], tuple(args))
            d = R.defs[e[1]]
            body = alpha(inl(d.body), {})
            s, lets = {}, []
            for (x, _), r in zip(d.params, args):
                if trivial(r): s[x] = r
                else:
                    y = Fresh.name(x); lets.append((y, r)); s[x] = Var(y)
            body = subst(body, s)
            for y, r in reversed(lets): body = ('let', y, r, body)
            return body
    keep = rec | {R.main}
    defs = [Def(f, R.defs[f].params, R.defs[f].ret, inl(R.defs[f].body)) for f in R.defs if f in keep]
    live, _ = closure(Program(defs, R.holes, R.main), R.main)
    return Program([d for d in defs if d.name in live], R.holes, R.main)

# ----------------------------------------------------------------- continuation (hole-sequential) form
def cform(e):
    """Continuation-based normalization: every hole call is named by a let, and the
    context of a let or of a match is moved inside it (Section 10.5 of the textbook)."""
    def cf(e, K):
        k = e[0]
        if k in ('lit', 'var'): return K(e)
        if k in ('op', 'hole', 'call'):
            def go(i, acc):
                if i == len(e[2]):
                    if k == 'op': return K(('op', e[1], tuple(acc)))
                    r = Fresh.name('r')
                    return ('let', r, (k, e[1], tuple(acc)), K(Var(r)))
                return cf(e[2][i], lambda a: go(i + 1, acc + [a]))
            return go(0, [])
        if k == 'let':
            def bound(a):
                if trivial(a): return cf(subst(e[3], {e[1]: a}), K)
                return ('let', e[1], a, cf(e[3], K))
            return cf(e[2], bound)
        if k == 'match':
            return cf(e[1], lambda a: ('match', a, tuple((p, cf(b, K)) for p, b in e[2])))
    return cf(e, lambda a: a)

def renormalize(P_holes, e, params):
    """Run the specializer again on a closed-form expression (no calls), with no static
    input, to fold what cform exposed."""
    P = Program([Def('m', params, 'B', e)], P_holes, 'm')
    m = Mix(P)
    return m.reduce(e, {x: Var(x) for x, _ in params}, False)

def cform_program(R):
    """Continuation form of the main definition of a residual program, folded again."""
    d = R.defs[R.main]
    defs = [Def(d.name, d.params, d.ret, cform(d.body))] + [x for x in R.defs.values() if x.name != R.main]
    R2, _ = mix(Program(defs, R.holes, R.main), {})
    return compress(R2)

# ----------------------------------------------------------------- The Trick
def trick(R, var, lo, hi):
    """Bounded static variation: tabulate the residual predicate over the finite static
    range lo..hi of the dynamic variable var.  Returns (table, verdict)."""
    d = R.defs[R.main]
    tab = []
    for v in range(lo, hi + 1):
        R2, _ = mix(R, {var: v})
        r = compress(R2).defs[R2.main].body
        tab.append((v, r[1] if r[0] == 'lit' else None))
    if any(t is None or type(t) is not bool for _, t in tab): return tab, ('Unknown',)
    good = [v for v, t in tab if t]
    if len(good) == len(tab): return tab, ('Holds',)
    if not good: return tab, ('Infeasible',)
    ivs, start, prev = [], good[0], good[0]
    for v in good[1:]:
        if v != prev + 1: ivs.append((start, prev)); start = v
        prev = v
    ivs.append((start, prev))
    return tab, ('Cond', ivs)

# ----------------------------------------------------------------- printing (mathematical notation)
def show_val(v):
    if type(v) is bool: return 'true' if v else 'false'
    if isinstance(v, str): return '"%s"' % v
    if isinstance(v, tuple): return '[' + ', '.join(show_val(x) for x in v) + ']'
    return str(v)
def show_pat(p):
    if p[0] == 'pvar': return p[1]
    if p[0] == 'plit': return show_val(p[1])
    return '(%s :: %s)' % (show_pat(p[1]), show_pat(p[2]))
def show(e):
    k = e[0]
    if k == 'lit': return show_val(e[1])
    if k == 'var': return e[1]
    if k == 'op':
        if len(e[2]) == 2 and e[1] != 'cons': return '(%s %s %s)' % (show(e[2][0]), e[1], show(e[2][1]))
        return '%s(%s)' % (e[1], ', '.join(show(a) for a in e[2]))
    if k == 'call': return '%s(%s)' % (e[1], ', '.join(show(a) for a in e[2]))
    if k == 'hole': return '?%s(%s)' % (e[1], ', '.join(show(a) for a in e[2]))
    if k == 'let': return 'let %s = %s in %s' % (e[1], show(e[2]), show(e[3]))
    if k == 'match':
        if not e[2]: return 'stuck(%s)' % show(e[1])
        return 'match %s {%s}' % (show(e[1]), '; '.join('%s => %s' % (show_pat(p), show(b)) for p, b in e[2]))
def show_def(d): return '%s(%s) = %s' % (d.name, ', '.join(x for x, _ in d.params), show(d.body))
def show_prog(P): return '\n'.join(show_def(d) for d in P.defs.values())

# ----------------------------------------------------------------- Scala 3 emitter (type level)
BOUND = {'I': 'Int', 'B': 'Boolean', 'S': 'String', 'L': 'Tuple'}
def tname(f): return f[0].upper() + f[1:]
def sc_val(v):
    if type(v) is bool: return 'true' if v else 'false'
    if isinstance(v, str): return '"%s"' % v
    if isinstance(v, tuple):
        if len(v) == 0: return 'EmptyTuple'
        if len(v) == 1: return '(%s *: EmptyTuple)' % sc_val(v[0])
        return '(' + ', '.join(sc_val(x) for x in v) + ')'
    return str(v) if v >= 0 else '(%d)' % v
def sc_pat(p):
    if p[0] == 'pvar': return p[1]
    if p[0] == 'plit': return sc_val(p[1])
    items, q = [], p
    while q[0] == 'pcons': items.append(q[1]); q = q[2]
    if q == PNil and len(items) >= 2: return '(' + ', '.join(sc_pat(x) for x in items) + ')'
    return '(%s *: %s)' % (sc_pat(p[1]), sc_pat(p[2]))

class ScalaTL:
    """The promoted program: one match type or alias per definition; holes are
    type-constructor parameters threaded through every definition that needs them."""
    def __init__(self, P, strict=False):
        self.P, self.strict = P, strict
        self.uses = {f: set(holes_of(d.body)) for f, d in P.defs.items()}
        changed = True
        while changed:
            changed = False
            for f, d in P.defs.items():
                for g in calls_of(d.body):
                    if not self.uses[g] <= self.uses[f]: self.uses[f] |= self.uses[g]; changed = True
    def hparams(self, f): return [h for h in self.P.holes if h in self.uses[f]]
    def hdecl(self, h):
        ps, r = self.P.holes[h]
        return '%s[%s] <: %s' % (tname(h), ', '.join('_ <: ' + BOUND[s] for s in ps), BOUND[r])
    def ty(self, e, params):
        k = e[0]
        if k == 'lit': return sc_val(e[1])
        if k == 'var': return tname(e[1]) if e[1] in params else e[1]
        if k == 'op':
            a = [self.ty(x, params) for x in e[2]]
            if e[1] == 'cons': return '(%s *: %s)' % (a[0], a[1])
            if e[1] == '!': return '![%s]' % a[0]
            return '(%s %s %s)' % (a[0], e[1], a[1])
        if k == 'call':
            a = [tname(h) for h in self.hparams(e[1])] + [self.ty(x, params) for x in e[2]]
            return tname(e[1]) + ('[%s]' % ', '.join(a) if a else '')
        if k == 'hole': return '%s[%s]' % (tname(e[1]), ', '.join(self.ty(x, params) for x in e[2]))
        if k == 'let':                               # a let is a match on a one-element tuple
            body = self.ty(e[3], params)
            if self.strict and self.sort(e[2]) in ('I', 'B', 'S'):   # forcing: x == x folds only for a value
                body = '((%s == %s) match { case true => %s })' % (e[1], e[1], body)
            return '(Tuple1[%s] match { case Tuple1[%s] => %s })' % (self.ty(e[2], params), e[1], body)
        if k == 'match':
            if not e[2]: return 'Stuck[%s]' % self.ty(e[1], params)
            return '(%s match { %s })' % (self.ty(e[1], params), '; '.join(
                'case %s => %s' % (sc_pat(p), self.ty(b, params)) for p, b in e[2]))
    def sort(self, e):
        k = e[0]
        if k == 'lit':
            return 'B' if type(e[1]) is bool else 'I' if type(e[1]) is int else 'S' if isinstance(e[1], str) else 'L'
        if k == 'op': return 'L' if e[1] == 'cons' else 'I' if e[1] in ('+', '-', '*', '/', '%') else 'B'
        if k == 'call': return self.P.defs[e[1]].ret
        if k == 'hole': return self.P.holes[e[1]][1]
        return None
    def definition(self, f):
        d = self.P.defs[f]
        ps = [self.hdecl(h) for h in self.hparams(f)] + ['%s <: %s' % (tname(x), BOUND[s]) for x, s in d.params]
        body = self.ty(d.body, {x for x, _ in d.params})
        is_match = d.body[0] == 'let' or (d.body[0] == 'match' and len(d.body[2]) > 0)
        if is_match: body = body[1:-1]
        head = 'type %s%s' % (tname(f), '[%s]' % ', '.join(ps) if ps else '')
        return '%s%s = %s' % (head, ' <: ' + BOUND[d.ret] if is_match else '', body)
    def apply(self, f, bindings, args):
        """The type that applies definition f to hole bindings (hole -> type name) and argument types."""
        a = [bindings[h] for h in self.hparams(f)] + list(args)
        return tname(f) + ('[%s]' % ', '.join(a) if a else '')
    def source(self, obj, lines=()):
        out = ['// generated by refspec.py -- do not edit', 'import scala.compiletime.ops.int.*',
               'import scala.compiletime.ops.any.{==, !=}', 'import scala.compiletime.ops.boolean.{&&, ||, !}', '',
               'object %s:' % obj, '  final class NoValue', '  type Stuck[X] = X match { case NoValue => Nothing }']
        out += ['  ' + self.definition(f) for f in self.P.defs]
        out += ['  ' + l for l in lines]
        return '\n'.join(out) + '\n'
