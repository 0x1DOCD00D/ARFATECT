#!/usr/bin/env python3
"""selection.py -- RD2 on the running example: selection by hole irrelevance, staged
composition of residuals, and cutoff by residual equality.  The obligations are those of
the incremental-compilation experiment (sbt/): five closed obligations that differ in the
shipping cost, and the fact net(1000) = 900 that the file ViaAlias.scala checks."""
import sys, os
sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)))
from refspec import *
from example import *

def canon(e, ren=None, n=None):
    """Rename bound variables in order of occurrence: alpha-equal terms get equal text."""
    ren = {} if ren is None else ren
    n = [0] if n is None else n
    k = e[0]
    if k == 'lit': return e
    if k == 'var': return Var(ren.get(e[1], e[1]))
    if k in ('op', 'call', 'hole'): return (k, e[1], tuple(canon(a, ren, n) for a in e[2]))
    if k == 'let':
        b = canon(e[2], ren, n); n[0] += 1; y = 'b%d' % n[0]
        return ('let', y, b, canon(e[3], {**ren, e[1]: y}, n))
    if k == 'match':
        s = canon(e[1], ren, n); cs = []
        for p, b in e[2]:
            r2 = {}
            for x in pvars(p): n[0] += 1; r2[x] = 'b%d' % n[0]
            cs.append((rename_pat(p, r2), canon(b, {**ren, **r2}, n)))
        return ('match', s, tuple(cs))

def residual(Q, static):
    R, m = mix(Q, static)
    C = compress(R)
    return C, m.steps

price_model = model_def('priceModel', HOLES['price'], [(('A',), 30), (('C',), 20)])
fact_net = Def('factNet', [], 'B', Op('==', Call('net', Lit(1000)), Lit(900)))
PF = Program([subtotal, net, checkout, main, fact_net], HOLES, 'factNet')

OBLIGATIONS = [('Closed%d' % i, P, {'cart': CART, 's': s}) for i, s in enumerate((0, 10, 30, 40, 50))]
OBLIGATIONS.append(('ViaAlias', PF, {}))
CURRENT = {'discount': discountV1, 'voucher': voucherV1}

if __name__ == '__main__':
    print('=== 1. selection by hole irrelevance (current library: discountV1, voucherV1)')
    print('%-9s %-22s %-10s %-9s %s' % ('obligation', 'changed functions', 'decision', 'steps', 'residual with exactly the changed functions dynamic'))
    selected = defaultdict(int)
    for name, Q, static in OBLIGATIONS:
        for C in (('discount',), ('voucher',), ('discount', 'voucher')):
            bound = {'price': price_model, **{h: d for h, d in CURRENT.items() if h not in C}}
            R, steps = residual(link(Q, bound), static)
            hs = set()
            for d in R.defs.values(): hs |= holes_of(d.body)
            decision = 'check' if hs & set(C) else 'skip'
            if decision == 'check': selected[C] += 1
            print('%-9s %-22s %-10s %-9d %s' % (name, '{' + ', '.join(C) + '}', decision, steps, show(R.defs[R.main].body)))
    for C, k in selected.items(): print('selected for change of {%s}: %d of %d' % (', '.join(C), k, len(OBLIGATIONS)))
    print('selected for change of {voucher}: %d of %d' % (selected.get(('voucher',), 0), len(OBLIGATIONS)))

    print('\n=== 2. staged composition: the residual for a change set from the residual for the volatile set')
    for s in (30, 50):
        RV, steps_v = residual(link(P, {'price': price_model}), {'cart': CART, 's': s})        # both library holes dynamic
        KV = cform_program(RV)
        print('s = %d  R_V (continuation form, %d nodes, %d reduce steps from the full program):' % (s, size(KV.defs[KV.main].body), steps_v))
        print('   ' + show(KV.defs[KV.main].body))
        for C, U in ((('voucher',), 'discount'), (('discount',), 'voucher')):
            staged, steps_s = residual(link(KV, {U: CURRENT[U]}), {})
            direct, steps_d = residual(link(P, {'price': price_model, U: CURRENT[U]}), {'cart': CART, 's': s})
            ks, kd = cform_program(staged), cform_program(direct)
            a = canon(ks.defs[ks.main].body); b = canon(kd.defs[kd.main].body)
            print('   changed {%s}: staged %-3d steps, direct %-3d steps, alpha-equal continuation forms: %s' % (C[0], steps_s, steps_d, a == b))
            print('      staged: ' + show(a))
            if a != b:
                print('      direct: ' + show(b))
                agree = []
                for cand in (discountV1, discountV2, discountV3, discountV4):   # the two forms are Kleene equal under every candidate
                    oa = run(link(Program([Def('m', [], 'B', a)], {C[0]: HOLES[C[0]]}, 'm'), {C[0]: cand}), [], {})
                    ob = run(link(Program([Def('m', [], 'B', b)], {C[0]: HOLES[C[0]]}, 'm'), {C[0]: cand}), [], {})
                    agree.append((cand.name, show_val(oa), show_val(ob)))
                print('      values under candidate bindings (staged, direct): ' + ', '.join('%s: %s/%s' % t for t in agree))

    print('\n=== 3. cutoff by residual equality: a static function is refactored (discountV1 -> discountV3)')
    for label, static in (('D1 (closed, s = 30)', {'cart': CART, 's': 30}), ('D5 (s dynamic)', {'cart': CART})):
        r1, _ = residual(link(P, {'price': price_model, 'discount': discountV1, 'voucher': voucherV1}), static)
        r3, _ = residual(link(P, {'price': price_model, 'discount': discountV3, 'voucher': voucherV1}), static)
        r2, _ = residual(link(P, {'price': price_model, 'discount': discountV2, 'voucher': voucherV1}), static)
        a, b, c = (canon(r.defs[r.main].body) for r in (r1, r3, r2))
        print('%-22s V1: %-22s V3: %-22s equal: %-5s | V2: %-22s equal to V1: %s' % (label, show(a), show(b), a == b, show(c), a == c))

    print('\n=== 4. a static function is edited (voucherV1 -> p - v - 1) in division D2 (discount dynamic)')
    voucherE = Def('voucherV1', [('p', 'I'), ('v', 'I')], 'I', Op('-', Op('-', Var('p'), Var('v')), Lit(1)))
    for label, v in (('before', voucherV1), ('after', voucherE)):
        r, _ = residual(link(P, {'price': price_model, 'voucher': v}), {'cart': CART, 's': 30})
        kr = cform_program(r); k = canon(kr.defs[kr.main].body)
        print('%-7s %s' % (label, show(k)))

    print('\n=== 5. a static client function is edited (subtotal: factors commuted), division with both library holes dynamic')
    subtotal2 = Def('subtotal', [('cart', 'L')], 'I',
        Match(Var('cart'), (PLit(()), Lit(0)),
              (PCons(PTup(PVar('sku'), PVar('q')), PVar('t')),
               If(Op('==', Var('q'), Lit(0)), Call('subtotal', Var('t')),
                  Op('+', Op('*', Var('q'), Hole('price', Var('sku'))), Call('subtotal', Var('t')))))))
    P_edit = Program([subtotal2, net, checkout, main], HOLES, 'main')
    for s in (0, 10, 30, 40, 50):
        ra, sa = residual(link(P, {'price': price_model}), {'cart': CART, 's': s})
        rb, sb = residual(link(P_edit, {'price': price_model}), {'cart': CART, 's': s})
        ka, kb = cform_program(ra), cform_program(rb)
        print('s = %-2d  re-specialization %d reduce steps; residual alpha-equal to the old one: %s' %
              (s, sb, canon(ka.defs[ka.main].body) == canon(kb.defs[kb.main].body)))

    print('\n=== 6. the twenty code-fact obligations of the sbt project under the same client edit')
    import re, glob
    P_fact = lambda prog, cart, r: Program(list(prog.defs.values()) + [Def('fact', [], 'B', Op('==', Call('subtotal', Lit(cart)), Lit(r)))], HOLES, 'fact')
    same_res, steps_total, n_facts = 0, 0, 0
    for path in sorted(glob.glob(os.path.join(os.path.dirname(os.path.abspath(__file__)), 'sbt/src/main/scala/obl/SubtotalFact*.scala'))):
        m = re.search(r'Subtotal\[PriceModel, \((.*)\)\] =:= (\d+)\]', open(path).read())
        cart = tuple((a, int(b)) for a, b in re.findall(r'\("(\w+)", (\d+)\)', m.group(1)))
        r = int(m.group(2))
        ra, _ = residual(link(P_fact(P, cart, r), {'price': price_model}), {})
        rb, sb = residual(link(P_fact(P_edit, cart, r), {'price': price_model}), {})
        n_facts += 1; steps_total += sb
        same_res += (canon(ra.defs[ra.main].body) == canon(rb.defs[rb.main].body) == Lit(True))
    print('%d code-fact obligations; residual is the constant true before and after the edit for %d of them; %d reduce steps in total' % (n_facts, same_res, steps_total))

    print('\n=== 7. Algorithm ValidateChange on the 26 obligations of the sbt project and its four edits')
    def all_holes(R):
        hs = set()
        for d in R.defs.values(): hs |= holes_of(d.body)
        return hs
    def value_of(R, bindings):          # the reference evaluator stands in for the compiler here
        try: return show_val(run(link(R, bindings), [], {}))
        except Undef: return 'no value'
    def validate_change(rec, C, P_new, B_new):
        """rec = [P, static, w, RV, verdict]; returns (how, verdict)."""
        Pold, static, w, RV, nu = rec
        V = ('discount', 'voucher')
        stable = closure(link(Pold, {'price': price_model}), Pold.main)[0]
        affected = {h for h in V if B_new[h].name in C}
        if C & stable:
            R2, _ = residual(link(P_new, {'price': price_model}), static)
            same = canon(R2.defs[R2.main].body) == canon(RV.defs[RV.main].body)
            if same and not affected: return 'cutoff', nu
            rec[3] = RV = R2
        else:
            if not affected: return 'unaffected', nu
            RA, _ = residual(link(RV, {h: B_new[h] for h in V if h not in affected}), {})
            if not (all_holes(RA) & affected): return 'irrelevant', nu
        rec[4] = value_of(RV, B_new)
        return 'check', rec[4]
    def records():
        recs = []
        for name, Q, static in OBLIGATIONS:
            RV, _ = residual(link(Q, {'price': price_model}), static)
            recs.append((name, [Q, static, True, RV, value_of(RV, CURRENT)]))
        for path in sorted(glob.glob(os.path.join(os.path.dirname(os.path.abspath(__file__)), 'sbt/src/main/scala/obl/SubtotalFact*.scala'))):
            m = re.search(r'Subtotal\[PriceModel, \((.*)\)\] =:= (\d+)\]', open(path).read())
            cart = tuple((a, int(b)) for a, b in re.findall(r'\("(\w+)", (\d+)\)', m.group(1)))
            Q = P_fact(P, cart, int(m.group(2)))
            RV, _ = residual(link(Q, {'price': price_model}), {})
            recs.append((os.path.basename(path)[:-6], [Q, {}, True, RV, value_of(RV, CURRENT)]))
        return recs
    def edited(Q, new_subtotal):
        return Program([new_subtotal if d.name == 'subtotal' else d for d in Q.defs.values()], Q.holes, Q.main)
    disc_faulty = Def('discountV1', discountV2.params, 'I', discountV2.body)
    disc_refac = Def('discountV1', discountV3.params, 'I', discountV3.body)
    EDITS = [('Voucher edited', {'voucherV1'}, None, {'discount': discountV1, 'voucher': voucherE}),
             ('Discount made faulty', {'discountV1'}, None, {'discount': disc_faulty, 'voucher': voucherV1}),
             ('Discount refactored', {'discountV1'}, None, {'discount': disc_refac, 'voucher': voucherV1}),
             ('Subtotal edited', {'subtotal'}, subtotal2, CURRENT)]
    for label, C, new_sub, B_new in EDITS:
        recs = records()
        assert all(r[4] == 'true' for _, r in recs)
        outcome, changed = defaultdict(int), []
        for name, rec in recs:
            P_new = edited(rec[0], new_sub) if new_sub is not None else rec[0]
            reach = bool(C & (closure(link(rec[0], {'price': price_model, **CURRENT}), rec[0].main)[0]))
            if not reach: outcome['not reached (closure)'] += 1; continue
            how, verdict = validate_change(rec, C, P_new, B_new)
            outcome[how] += 1
            if verdict != 'true': changed.append('%s=%s' % (name, verdict))
        print('%-22s %s   verdicts that are no longer true: %s' % (label, dict(outcome), ', '.join(changed) or 'none'))
