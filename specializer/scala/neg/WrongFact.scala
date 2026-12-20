import Promoted.*
object WrongFact:
  val bad = summon[Net[DiscountV1, VoucherV1, 1000] =:= 901]
