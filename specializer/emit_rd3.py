#!/usr/bin/env python3
"""emit_rd3.py -- additional measurements for the client-obligation section (RD3):
  1. the published obligation in strict (forcing) mode;
  2. a candidate that has no value at the client's call (verdict Unknown);
  3. a client whose voucher path asks the price service an unrecorded question;
  4. the residual region outside the bounded range (32-bit wrap-around).
Prints the value-level results and writes Scala sources to <out>/Rd3Extra.scala and <out>/neg/."""
import sys, os
sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)))
from refspec import *
from example import *

out = sys.argv[1] if len(sys.argv) > 1 else '.'
def write(name, text):
    os.makedirs(os.path.dirname(os.path.join(out, name)) or '.', exist_ok=True)
    open(os.path.join(out, name), 'w').write(text)
def named(name, C): d = C.defs[C.main]; return Def(name, d.params, d.ret, d.body)
def outcome(Q, args):
    try: return show_val(run(Q, args, {}))
    except Undef as u: return 'no value (%s)' % u

eta = {'price': remote_price, **lib(discountV1, voucherV1)}
tr = []; run(P, [CART, 30], eta, tr)
entries = [(a, r) for kind, f, a, r in tr if kind == 'env' and f == 'price']
price_model = model_def('priceModel', HOLES['price'], entries)
LIBH = {'discount': HOLES['discount'], 'voucher': HOLES['voucher']}

# ---- 1. the published obligation of division D3, emitted with forcing lets
P3 = link(P, {'price': price_model})
R3, _m3 = mix(P3, {'cart': CART}); _steps3 = _m3.steps; C3 = compress(R3); K3 = cform_program(C3)
print('1. published obligation:', show(K3.defs[K3.main].body))

# ---- 2. a candidate without a value at the client's call: defined only for p <= 500
discountV5 = Def('discountV5', [('p', 'I'), ('d', 'I')], 'I',
                 Match(Op('<=', Var('p'), Lit(500)),
                       (PLit(True), Op('-', Var('p'), Op('/', Op('*', Var('p'), Var('d')), Lit(100))))))
print('2. value level, candidate discountV5, s = 30:',
      outcome(link(P3, {'discount': discountV5, 'voucher': voucherV1}), [CART, 30]))
OBL = Program([named('obl', K3)], C3.holes, 'obl')
try:
    Rb, _ = mix(link(OBL, {'discount': discountV5, 'voucher': voucherV1}), {'s': 30})
    print('   residual with discountV5 bound, s = 30:', show(compress(Rb).defs[Rb.main].body))
except Undef as u: print('   residual: no value', u)

# ---- 3. a client whose voucher path asks the price service for an article that was never recorded
netW = Def('net', [('sum', 'I')], 'I',
    Let('p', Hole('discount', Var('sum'), Lit(10)),
        If(Op('<', Var('p'), Lit(950)), Var('p'),
           Op('+', Hole('voucher', Var('p'), Lit(50)), Hole('price', Lit('W'))))))
PW = Program([subtotal, netW, checkout, main], HOLES, 'main')
trW = []; wW = run(PW, [CART, 30], eta, trW)
print('3. recorded run of the wrapping client: result', show_val(wW), ' environment facts:',
      [(f, a, r) for kind, f, a, r in trW if kind == 'env'])
PW3 = link(PW, {'price': price_model})
RW, _ = mix(PW3, {'cart': CART}); CW = compress(RW); KW = cform_program(CW)
print('   residual (direct):      ', show(CW.defs[CW.main].body))
print('   residual (continuation):', show(KW.defs[KW.main].body))
real = {'price': lambda sku: {'A': 30, 'B': 45, 'C': 20, 'D': 70, 'W': 5}[sku]}
for cand in (discountV1, discountV2):
    model_side = outcome(link(PW3, {'discount': cand, 'voucher': voucherV1}), [CART, 30])
    Q = link(PW, {'discount': cand, 'voucher': voucherV1})
    try: real_side = show_val(run(Q, [CART, 30], real))
    except Undef as u: real_side = 'no value (%s)' % u
    print('   %-11s with the recorded model: %-28s with the real service: %s' % (cand.name, model_side, real_side))

# ---- 4. outside the bounded range the region s <= 50 is not the residual: 32-bit wrap-around
P5 = link(P, {'price': price_model, 'discount': discountV1, 'voucher': voucherV1})
for s in (50, 51, 100, 2147482747, 2147482748, 2147482879):
    print('4. s = %-11d test value: %s' % (s, outcome(P5, [CART, s])))

# ---- 5. sizes and reduction steps of the worked example of the RD3 section
print('5. source closure (price model bound): %d nodes; direct residual: %d nodes; continuation form: %d nodes; '
      'specialization: %d Reduce invocations' % (sum(size(d.body) for d in P3.defs.values()),
      size(C3.defs[C3.main].body), size(K3.defs[K3.main].body), _steps3))
for cand in (discountV1, discountV2, discountV3, discountV4):
    Rb, mb = mix(link(OBL, {'discount': cand, 'voucher': voucherV1}), {}); Cb = compress(Rb)
    tab, verdict = trick(Cb, 's', 0, 100)
    R1, m1 = mix(Cb, {'s': 30})
    print('   %-11s answer at (1000, 10): %-5s residual in s: %-22s (%d steps)  Trick over 0..100: %s, true for %d of %d; '
          'one table entry: %d steps' % (cand.name, show_val(run(Program([cand], {}, cand.name), [1000, 10], {})),
          show(Cb.defs[Cb.main].body), mb.steps, verdict, sum(1 for _, t in tab if t), len(tab), m1.steps))

# ---- 6. The Trick applied to the answer of a hole: the admissible answers of discount(1000, 10)
#         (voucher bound to version 1, s = 30); the continuation is the body of the first let
P2 = link(P, {'price': price_model, 'voucher': voucherV1})
R2, _ = mix(P2, {'cart': CART, 's': 30}); K2 = cform_program(compress(R2))
b2 = K2.defs[K2.main].body
assert b2[0] == 'let' and b2[2][0] == 'hole'
CONT = Program([Def('cont', [(b2[1], 'I')], 'B', b2[3])], {}, 'cont')
print('6. continuation of ?discount(1000, 10):  %s  =>  %s' % (b2[1], show(b2[3])))
tabA, verdictA = trick(CONT, b2[1], 0, 2000)
print('   The Trick over the answers 0..2000:', verdictA, ' true for', sum(1 for _, t in tabA if t), 'of', len(tabA))
for cand in (discountV1, discountV2, discountV3, discountV4):
    a = run(Program([cand], {}, cand.name), [1000, 10], {})
    print('   %-11s answers %-5d admissible: %s' % (cand.name, a, dict(tabA)[a]))

# ---- Scala sources
RP = Program([named('oblRD3', K3), named('oblW', KW), discountV5], HOLES, 'oblRD3')
strict = ScalaTL(RP, strict=True)
lines = ['import Promoted.{PriceModel, DiscountV1, DiscountV2, DiscountV3, DiscountV4, VoucherV1}', '',
         '// 1. the published obligation with forcing lets, checked against four candidates',
         'val s1 = summon[OblRD3[DiscountV1, VoucherV1, 30] =:= true]',
         'val s2 = summon[OblRD3[DiscountV2, VoucherV1, 30] =:= false]',
         'val s3 = summon[OblRD3[DiscountV3, VoucherV1, 30] =:= true]',
         'val s4 = summon[OblRD3[DiscountV4, VoucherV1, 30] =:= false]',
         '// 3. the wrapping client: the recorded path is covered, so version 1 is validated',
         'val w1 = summon[OblW[DiscountV1, VoucherV1, 30] =:= true]']
write('Rd3Extra.scala', strict.source('Rd3Extra', lines))
neg = {
 'Rd3PartialTrue':     'val bad = summon[OblRD3[DiscountV5, VoucherV1, 30] =:= true]',
 'Rd3PartialFalse':    'val bad = summon[OblRD3[DiscountV5, VoucherV1, 30] =:= false]',
 'Rd3UnrecordedTrue':  'val bad = summon[OblW[DiscountV2, VoucherV1, 30] =:= true]',
 'Rd3UnrecordedFalse': 'val bad = summon[OblW[DiscountV2, VoucherV1, 30] =:= false]',
}
for name, line in neg.items():
    write('neg/%s.scala' % name, 'import Promoted.{PriceModel, DiscountV1, DiscountV2, VoucherV1}\nimport Rd3Extra.*\nobject %s:\n  %s\n' % (name, line))
print('emitted to', out)
