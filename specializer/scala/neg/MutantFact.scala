import Mutant.*
object MutantFact:
  val bad = summon[Net[DiscountV1, VoucherV1, 1000] =:= 900]
