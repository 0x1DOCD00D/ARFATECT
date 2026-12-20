import Promoted.*
object ScalacAsMix:
  // the compiler is asked to prove the full obligation with one input left abstract
  def openShipping[S <: Int] = summon[Main[PriceModel, DiscountV1, VoucherV1, Cart, S] =:= true]
  def openDiscount[D[_ <: Int, _ <: Int] <: Int] = summon[Main[PriceModel, D, VoucherV1, Cart, 30] =:= true]
  def openPrice[Api[_ <: String] <: Int] = summon[Main[Api, DiscountV1, VoucherV1, Cart, 30] =:= true]
