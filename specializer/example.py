#!/usr/bin/env python3
"""example.py -- the running example of the manuscript, executed end to end."""
import sys, os
sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)))
from refspec import *

# ---- the pricing library, version 1, and three candidate releases
def discount_def(name, divisor):
    return Def(name, [('p', 'I'), ('d', 'I')], 'I', Op('-', Var('p'), Op('/', Op('*', Var('p'), Var('d')), Lit(divisor))))
discountV1 = discount_def('discountV1', 100)
discountV2 = discount_def('discountV2', 1000)                     # the faulty candidate of the proposal
discountV3 = Def('discountV3', [('p', 'I'), ('d', 'I')], 'I',      # a refactoring: multiply by the complement
                 Op('/', Op('*', Var('p'), Op('-', Lit(100), Var('d'))), Lit(100)))
discountV4 = Def('discountV4', [('p', 'I'), ('d', 'I')], 'I',      # a surcharge instead of a discount
                 Op('+', Var('p'), Op('/', Op('*', Var('p'), Var('d')), Lit(100))))
voucherV1 = Def('voucherV1', [('p', 'I'), ('v', 'I')], 'I', Op('-', Var('p'), Var('v')))

# ---- the client
subtotal = Def('subtotal', [('cart', 'L')], 'I',
    Match(Var('cart'),
          (PLit(()), Lit(0)),
          (PCons(PTup(PVar('sku'), PVar('q')), PVar('t')),
           If(Op('==', Var('q'), Lit(0)),
              Call('subtotal', Var('t')),
              Op('+', Op('*', Hole('price', Var('sku')), Var('q')), Call('subtotal', Var('t')))))))
net = Def('net', [('sum', 'I')], 'I',
    Let('p', Hole('discount', Var('sum'), Lit(10)),
        If(Op('<', Var('p'), Lit(950)), Var('p'), Hole('voucher', Var('p'), Lit(50)))))
checkout = Def('checkout', [('cart', 'L'), ('s', 'I')], 'I',
    Op('+', Call('net', Call('subtotal', Var('cart'))), Var('s')))
main = Def('main', [('cart', 'L'), ('s', 'I')], 'B', Op('<=', Call('checkout', Var('cart'), Var('s')), Lit(950)))
HOLES = {'price': (['S'], 'I'), 'discount': (['I', 'I'], 'I'), 'voucher': (['I', 'I'], 'I')}
P = Program([subtotal, net, checkout, main], HOLES, 'main')

CART = (('A', 20), ('B', 0), ('C', 20))
def remote_price(sku): return {'A': 30, 'B': 45, 'C': 20, 'D': 70}[sku]     # stands for the remote service
def lib(d, v):   # an environment built from library definitions
    Q = Program([d, v], {}, d.name)
    return {'discount': lambda p, k: ev(Q, d.body, {'p': p, 'd': k}, {}),
            'voucher': lambda p, k: ev(Q, v.body, {'p': p, 'v': k}, {})}

def banner(s): print('\n=== ' + s)

if __name__ == '__main__':
    banner('1. source program'); print(show_prog(P))

    banner('2. value-level run with the real environment, s = 30')
    eta = {'price': remote_price, **lib(discountV1, voucherV1)}
    tr = []
    w = run(P, [CART, 30], eta, tr)
    print('result:', show_val(w))
    for i, (kind, f, args, r) in enumerate(tr, 1):
        print('  e%-2d %-4s %s(%s) = %s' % (i, kind, f, ', '.join(show_val(a) for a in args), show_val(r)))

    banner('3. recorded model built from the environment facts of the trace')
    entries = [(args, r) for kind, f, args, r in tr if kind == 'env' and f == 'price']
    price_model = model_def('priceModel', HOLES['price'], entries)
    print(show_def(price_model))

    banner('4. division D1: everything static (closed obligation)')
    P1 = link(P, {'price': price_model, 'discount': discountV1, 'voucher': voucherV1})
    print('replay result:', show_val(run(P1, [CART, 30], {})))
    log = []; div, res = bta(P1, [S, S], log)
    for it, dv, rs in log: print('  BTA iteration', it, dv, rs)
    R1, m1 = mix(P1, {'cart': CART, 's': 30})
    print(show_prog(compress(R1)))

    banner('5. division D5: only s dynamic')
    log = []; div, res = bta(P1, [S, D], log)
    for it, dv, rs in log: print('  BTA iteration', it, dv, rs)
    R5, m5 = mix(P1, {'cart': CART})
    for ev_ in m5.log: print('  ', ev_[0], ev_[1], ev_[2] if ev_[0] == 'emit' else (ev_[2], [(i, show_val(v)) for i, v in ev_[3]]))
    print('residual:'); print(show_prog(R5)); print('compressed:'); C5 = compress(R5); print(show_prog(C5))
    tab, verdict = trick(C5, 's', 0, 100)
    print('The Trick over s in 0..100:', verdict, ' true for', sum(1 for _, t in tab if t), 'of', len(tab))

    banner('6. division D2 (RD2): discount is volatile, the rest is stable, s = 30')
    P2 = link(P, {'price': price_model, 'voucher': voucherV1})
    log = []; div, res = bta(P2, [S, S], log)
    for it, dv, rs in log: print('  BTA iteration', it, dv, rs)
    R2, m2 = mix(P2, {'cart': CART, 's': 30})
    for ev_ in m2.log: print('  ', ev_[0], ev_[1], ev_[2] if ev_[0] == 'emit' else (ev_[2], [(i, show_val(v)) for i, v in ev_[3]]))
    C2 = compress(R2); print('compressed:'); print(show_prog(C2))
    K2 = cform(C2.defs[C2.main].body); K2 = renormalize(C2.holes, K2, C2.defs[C2.main].params)
    print('continuation form:'); print('  ' + show(K2))
    print('sizes: source closure', sum(size(d.body) for d in P2.defs.values()), ' residual', size(C2.defs[C2.main].body),
          ' reduce steps', m2.steps)
    for cand in (discountV1, discountV2, discountV3, discountV4):
        B = link(C2, {'discount': cand})
        Rb, mb = mix(B, {})
        direct = run(link(P2, {'discount': cand}), [CART, 30], {})
        print('  bind %-11s residual verdict %-6s direct %-6s residual reduce steps %d' %
              (cand.name, show(compress(Rb).defs[Rb.main].body), show_val(direct), mb.steps))

    banner('7. division D2b: voucher is volatile, discount is stable (hole irrelevance)')
    P2b = link(P, {'price': price_model, 'discount': discountV1})
    R2b, _ = mix(P2b, {'cart': CART, 's': 30})
    C2b = compress(R2b); print(show_prog(C2b))
    print('holes in the static closure:', sorted(closure(P2b, 'main')[1]), ' holes in the residual:',
          sorted(holes_of(C2b.defs[C2b.main].body)))

    banner('8. division D3 (RD3): library holes discount and voucher dynamic, s dynamic')
    P3 = link(P, {'price': price_model})
    log = []; div, res = bta(P3, [S, D], log)
    for it, dv, rs in log: print('  BTA iteration', it, dv, rs)
    R3, m3 = mix(P3, {'cart': CART})
    for ev_ in m3.log: print('  ', ev_[0], ev_[1], ev_[2] if ev_[0] == 'emit' else (ev_[2], [(i, show_val(v)) for i, v in ev_[3]]))
    C3 = compress(R3); print('compressed:'); print(show_prog(C3))
    K3 = cform(C3.defs[C3.main].body); K3 = renormalize(C3.holes, K3, C3.defs[C3.main].params)
    print('continuation form:'); print('  ' + show(K3))
    OBL = Program([Def('obl', C3.defs[C3.main].params, 'B', K3)], C3.holes, 'obl')
    for cand in (discountV1, discountV2, discountV3, discountV4):
        B = link(OBL, {'discount': cand, 'voucher': voucherV1})
        Rb, _ = mix(B, {})
        Cb = compress(Rb)
        tab, verdict = trick(Cb, 's', 0, 100)
        # stage commutation: bind first, then specialize the full program
        Rf, _ = mix(link(P3, {'discount': cand, 'voucher': voucherV1}), {'cart': CART})
        Cf = compress(Rf)
        print('  %-11s mix-then-bind: %-32s bind-then-mix: %-32s Trick: %s' %
              (cand.name, show(Cb.defs[Cb.main].body), show(Cf.defs[Cf.main].body), verdict))

    banner('9. division D4: the price service is dynamic, the cart is static')
    P4 = link(P, {'discount': discountV1, 'voucher': voucherV1})
    R4, m4 = mix(P4, {'cart': CART, 's': 30})
    C4 = compress(R4); print(show_prog(C4))
    print('continuation form:'); print('  ' + show(renormalize(C4.holes, cform(C4.defs[C4.main].body), C4.defs[C4.main].params)))

    banner('10. the textbook example of Section 12.3: (+ 7 (if (= x 0) 9 13))')
    e = Op('+', Lit(7), If(Op('==', Var('x'), Lit(0)), Lit(9), Lit(13)))
    print('  before:', show(e)); print('  after: ', show(renormalize({}, cform(e), [('x', 'I')])))

    banner('11. a static variable under dynamic control: generalization')
    loyalty = Def('loyalty', [('t', 'I'), ('pts', 'I')], 'I',
                  If(Op('>=', Var('t'), Lit(50)), Call('loyalty', Op('-', Var('t'), Lit(50)), Op('+', Var('pts'), Lit(1))), Var('pts')))
    lm = Def('lmain', [('t', 'I')], 'I', Call('loyalty', Var('t'), Lit(0)))
    PL = Program([loyalty, lm], {}, 'lmain')
    RL, mL = mix(PL, {}, max_variants=4)
    print(show_prog(RL)); print('  generalized:', sorted(mL.general))
    print('  check: source', run(PL, [230], {}), ' residual', run(RL, [230], {}))
