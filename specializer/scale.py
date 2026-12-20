#!/usr/bin/env python3
"""scale.py -- generates full and residual obligations for carts of growing length."""
import sys, os, time
sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)))
from refspec import *
from example import *
out = sys.argv[1]
for n in [int(x) for x in sys.argv[2:]]:
    cart = tuple((('A', 1 + i % 3) if i % 2 == 0 else ('C', 1 + i % 5)) for i in range(n))
    eta = {'price': remote_price, **lib(discountV1, voucherV1)}
    tr = []; w = run(P, [cart, 30], eta, tr)
    entries = [(('A',), 30), (('C',), 20)]
    price_model = model_def('priceModel', HOLES['price'], entries)
    PP = Program(list(P.defs.values()) + [price_model, discountV1, voucherV1], HOLES, 'main')
    tl = ScalaTL(PP)
    B1 = {'price': 'PriceModel', 'discount': 'DiscountV1', 'voucher': 'VoucherV1'}
    base = tl.source('Defs%d' % n, ['', 'type Cart = ' + sc_val(cart)])
    open('%s/Base%d.scala' % (out, n), 'w').write(base)
    open('%s/Full%d.scala' % (out, n), 'w').write(base + '  val full = summon[%s =:= %s]\n' % (tl.apply('main', B1, ['Cart', '30']), sc_val(w)))
    t0 = time.perf_counter()
    R, m = mix(link(P, {'price': price_model, 'voucher': voucherV1}), {'cart': cart, 's': 30})
    K = cform_program(compress(R))
    t1 = time.perf_counter()
    d = K.defs[K.main]
    RP = Program([Def('obl', d.params, d.ret, d.body), discountV1], {'discount': HOLES['discount']}, 'obl')
    rl = ScalaTL(RP)
    open('%s/Res%d.scala' % (out, n), 'w').write(rl.source('Res%d' % n, ['', 'val res = summon[Obl[DiscountV1] =:= %s]' % sc_val(w)]))
    print('n=%d result=%s subtotal=%d mix_steps=%d mix_time_ms=%.1f residual_size=%d' %
          (n, show_val(w), [r for k, f, a, r in tr if k == 'code' and f == 'subtotal'][-1], m.steps, (t1 - t0) * 1000, size(d.body)))
