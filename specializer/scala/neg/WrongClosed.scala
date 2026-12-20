import Promoted.*
object WrongClosed:
  val bad = summon[Main[PriceModel, DiscountV1, VoucherV1, Cart, 30] =:= false]
