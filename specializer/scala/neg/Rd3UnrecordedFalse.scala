import Promoted.{PriceModel, DiscountV1, DiscountV2, VoucherV1}
import Rd3Extra.*
object Rd3UnrecordedFalse:
  val bad = summon[OblW[DiscountV2, VoucherV1, 30] =:= false]
