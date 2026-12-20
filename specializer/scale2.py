#!/usr/bin/env python3
"""scale2.py -- k full obligations and k residual obligations in one compilation unit each
(amortizes compiler start-up): marginal cost per obligation."""
import sys, os
sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)))
from refspec import *
from example import *
out, n, k = sys.argv[1], int(sys.argv[2]), int(sys.argv[3])
price_model = model_def('priceModel', HOLES['price'], [(('A',), 30), (('C',), 20)])
PP = Program(list(P.defs.values()) + [price_model, discountV1, voucherV1], HOLES, 'main')
tl = ScalaTL(PP)
B1 = {'price': 'PriceModel', 'discount': 'DiscountV1', 'voucher': 'VoucherV1'}
eta = {'price': remote_price, **lib(discountV1, voucherV1)}
carts, full, defs, checks, steps = [], [], [], [], 0
for j in range(k):
    cart = tuple((('A', 1 + (i + j) % 3) if i % 2 == 0 else ('C', 1 + (i + 2 * j) % 5)) for i in range(n))
    w = run(P, [cart, 30], eta)
    carts.append('type Cart%d = %s' % (j, sc_val(cart)))
    full.append('val full%d = summon[%s =:= %s]' % (j, tl.apply('main', B1, ['Cart%d' % j, '30']), sc_val(w)))
    R, m = mix(link(P, {'price': price_model, 'voucher': voucherV1}), {'cart': cart, 's': 30}); steps += m.steps
    d = cform_program(compress(R)); d = d.defs[d.main]
    defs.append(Def('obl%d' % j, d.params, d.ret, d.body))
    checks.append('val res%d = summon[Obl%d[DiscountV1] =:= %s]' % (j, j, sc_val(w)))
open('%s/KBase.scala' % out, 'w').write(tl.source('KBase', [''] + carts))
open('%s/KFull.scala' % out, 'w').write(tl.source('KFull', [''] + carts + full))
rl = ScalaTL(Program(defs + [discountV1], {'discount': HOLES['discount']}, 'obl0'))
open('%s/KRes.scala' % out, 'w').write(rl.source('KRes', [''] + checks))
print('n=%d k=%d total mix steps=%d' % (n, k, steps))
