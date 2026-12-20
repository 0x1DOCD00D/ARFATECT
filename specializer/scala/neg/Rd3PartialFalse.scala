import Promoted.{PriceModel, DiscountV1, DiscountV2, VoucherV1}
import Rd3Extra.*
object Rd3PartialFalse:
  val bad = summon[OblRD3[DiscountV5, VoucherV1, 30] =:= false]
