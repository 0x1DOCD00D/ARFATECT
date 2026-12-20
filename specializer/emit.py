#!/usr/bin/env python3
"""emit.py -- generates the Scala 3 sources that the manuscript's measurements use."""
import sys, os
sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)))
from refspec import *
from example import *

out = sys.argv[1] if len(sys.argv) > 1 else '.'
def write(name, text):
    os.makedirs(os.path.dirname(os.path.join(out, name)) or '.', exist_ok=True)
    open(os.path.join(out, name), 'w').write(text)

eta = {'price': remote_price, **lib(discountV1, voucherV1)}
tr = []; run(P, [CART, 30], eta, tr)
entries = [(a, r) for kind, f, a, r in tr if kind == 'env' and f == 'price']
price_model = model_def('priceModel', HOLES['price'], entries)
LIBS = [discountV1, discountV2, discountV3, discountV4, voucherV1]
B1 = {'price': 'PriceModel', 'discount': 'DiscountV1', 'voucher': 'VoucherV1'}

# ---- Promoted.scala: the open TLP, the bindings, the closed obligation and one obligation per code fact
PP = Program(list(P.defs.values()) + [price_model] + LIBS, HOLES, 'main')
tl = ScalaTL(PP)
lines = ['', 'type Cart = ' + sc_val(CART), '',
         '// the closed obligation (division D1) and one obligation per code fact of the trace',
         'val closed = summon[%s =:= true]' % tl.apply('main', B1, ['Cart', '30'])]
n = 0
for kind, f, a, r in tr:
    if kind == 'code':
        n += 1
        lines.append('val fact%d = summon[%s =:= %s]' % (n, tl.apply(f, B1, [sc_val(x) for x in a]), sc_val(r)))
write('Promoted.scala', tl.source('Promoted', lines))

# ---- Residual.scala: residual obligations produced by mix for the divisions D2..D5
def residual(Q, static):
    R, _ = mix(Q, static); C = compress(R)
    return C, cform_program(C)
C2, K2 = residual(link(P, {'price': price_model, 'voucher': voucherV1}), {'cart': CART, 's': 30})
C3, K3 = residual(link(P, {'price': price_model}), {'cart': CART})
C4, K4 = residual(link(P, {'discount': discountV1, 'voucher': voucherV1}), {'cart': CART, 's': 30})
C5, K5 = residual(link(P, {'price': price_model, 'discount': discountV1, 'voucher': voucherV1}), {'cart': CART})
def named(name, C): d = C.defs[C.main]; return Def(name, d.params, d.ret, d.body)
RP = Program([named('oblRD2', K2), named('oblRD3direct', C3), named('oblRD3', K3), named('oblPrice', K4), named('oblS', K5)], HOLES, 'oblRD3')
rl = ScalaTL(RP)
lines = ['import Promoted.*', '',
         '// RD2: the volatile function is bound, the residual is evaluated (true, false, true, false)',
         'val rd2v1 = summon[OblRD2[DiscountV1] =:= true]',
         'val rd2v2 = summon[OblRD2[DiscountV2] =:= false]',
         'val rd2v3 = summon[OblRD2[DiscountV3] =:= true]',
         'val rd2v4 = summon[OblRD2[DiscountV4] =:= false]',
         '// RD3: a library candidate is bound; the shipping cost stays dynamic or is fixed',
         'val rd3a = summon[OblRD3[DiscountV1, VoucherV1, 30] =:= true]',
         'val rd3b = summon[OblRD3[DiscountV2, VoucherV1, 30] =:= false]',
         'val rd3c = summon[OblRD3[DiscountV2, VoucherV1, 10] =:= true]',
         'val rd3d = summon[OblRD3direct[DiscountV2, VoucherV1, 10] =:= true]',
         '// stage commutation: the residual with bound holes equals the full obligation',
         'val comm1 = summon[OblRD3[DiscountV1, VoucherV1, 30] =:= %s]' % tl.apply('main', B1, ['Cart', '30']),
         'val comm2 = summon[OblRD3[DiscountV2, VoucherV1, 30] =:= %s]' % tl.apply('main', {**B1, 'discount': 'DiscountV2'}, ['Cart', '30']),
         '// D4 and D5',
         'val d4 = summon[OblPrice[PriceModel] =:= true]',
         'val d5a = summon[OblS[50] =:= true]',
         'val d5b = summon[OblS[51] =:= false]',
         '',
         '// The Trick: the region S <= B agrees with the residual on every S in Lo..Hi',
         'type AllAgree[Discount[_ <: Int, _ <: Int] <: Int, Voucher[_ <: Int, _ <: Int] <: Int, B <: Int, Lo <: Int, Hi <: Int] <: Boolean =',
         '  (Lo <= Hi) match',
         '    case false => true',
         '    case true => (OblRD3[Discount, Voucher, Lo] == (Lo <= B)) match',
         '      case true => AllAgree[Discount, Voucher, B, Lo + 1, Hi]',
         '      case false => false',
         'val trick1 = summon[AllAgree[DiscountV1, VoucherV1, 50, 0, 100] =:= true]',
         'val trick2 = summon[AllAgree[DiscountV2, VoucherV1, 10, 0, 100] =:= true]',
         'val trick3 = summon[AllAgree[DiscountV2, VoucherV1, 50, 0, 100] =:= false]',
         'val trick4 = summon[AllAgree[DiscountV3, VoucherV1, 50, 0, 100] =:= true]']
write('Residual.scala', rl.source('Residual', lines))

# ---- negative files: each must be rejected by the compiler
neg = {
 'WrongClosed': 'val bad = summon[%s =:= false]' % tl.apply('main', B1, ['Cart', '30']),
 'WrongFact': 'val bad = summon[%s =:= 901]' % tl.apply('net', B1, ['1000']),
 'UnmodeledPoint': 'val bad = summon[%s =:= 0]' % tl.apply('subtotal', B1, [sc_val((('D', 1),))]),
 'WrongCandidate': 'val bad = summon[Residual.OblRD2[DiscountV2] =:= true]',
 'OpenResidual': 'def bad[S <: Int] = summon[Residual.OblS[S] =:= true]',
}
for name, line in neg.items():
    write('neg/%s.scala' % name, 'import Promoted.*\nobject %s:\n  %s\n' % (name, line))

# ---- the mutant of the client: p < 950 becomes p < 900 (survives the final assertion, killed by a code fact)
netM = Def('net', [('sum', 'I')], 'I',
    Let('p', Hole('discount', Var('sum'), Lit(10)),
        If(Op('<', Var('p'), Lit(900)), Var('p'), Hole('voucher', Var('p'), Lit(50)))))
PM = Program([subtotal, netM, checkout, main, price_model] + LIBS, HOLES, 'main')
tm = ScalaTL(PM)
write('Mutant.scala', tm.source('Mutant', ['', 'type Cart = ' + sc_val(CART),
      'val finalAssertionStillHolds = summon[%s =:= true]' % tm.apply('main', B1, ['Cart', '30']),
      'val netIsNow850 = summon[%s =:= 850]' % tm.apply('net', B1, ['1000'])]))
write('neg/MutantFact.scala', 'import Mutant.*\nobject MutantFact:\n  val bad = summon[%s =:= 900]\n' % tm.apply('net', B1, ['1000']))

# ---- Strictness.scala: the laziness gap and its repair by forcing lets
validateV1 = Def('validateV1', [('x', 'I')], 'B', Match(Op('<=', Var('x'), Lit(100000)), (PLit(True), Lit(True))))
validateV2 = Def('validateV2', [('x', 'I')], 'B', Match(Op('<=', Var('x'), Lit(500)), (PLit(True), Lit(True))))
netV = Def('netV', [('sum', 'I')], 'I', Let('ok', Hole('validate', Var('sum')), Let('p', Hole('discount', Var('sum'), Lit(10)), Var('p'))))
mainV = Def('mainV', [('sum', 'I')], 'B', Op('<=', Call('netV', Var('sum')), Lit(950)))
HV = {'validate': (['I'], 'B'), 'discount': (['I', 'I'], 'I')}
PV = Program([netV, mainV, validateV1, validateV2, discountV1], HV, 'mainV')
for cand in (validateV1, validateV2):
    try: r = show_val(run(link(PV, {'validate': cand, 'discount': discountV1}), [1000], {}))
    except Undef as u: r = 'undefined (%s)' % u
    print('value level, %s: %s' % (cand.name, r))
lazy, strict = ScalaTL(PV), ScalaTL(PV, strict=True)
write('Strictness.scala', lazy.source('Lazy', ['',
      'val v1 = summon[MainV[ValidateV1, DiscountV1, 1000] =:= true]',
      'val v2 = summon[MainV[ValidateV2, DiscountV1, 1000] =:= true]   // accepted although the value-level run has no value'])
      + '\n' + strict.source('Strict', ['', 'val v1 = summon[MainV[ValidateV1, DiscountV1, 1000] =:= true]']).split('\n', 4)[4])
write('neg/StrictStuck.scala', 'import Strict.*\nobject StrictStuck:\n  val bad = summon[MainV[ValidateV2, DiscountV1, 1000] =:= true]\n')
print('emitted to', out)
