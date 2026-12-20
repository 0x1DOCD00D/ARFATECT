import Promoted.*
import Residual.*
object GenericEq:
  // can the compiler itself prove, for every hole binding, that the residual equals the full obligation?
  def direct[D[_ <: Int, _ <: Int] <: Int, V[_ <: Int, _ <: Int] <: Int, S <: Int] =
    summon[OblRD3direct[D, V, S] =:= Main[PriceModel, D, V, Cart, S]]
  def shipping[S <: Int] = summon[OblS[S] =:= Main[PriceModel, DiscountV1, VoucherV1, Cart, S]]
