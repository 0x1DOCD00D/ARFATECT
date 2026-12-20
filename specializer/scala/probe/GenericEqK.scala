import Promoted.*
import Residual.*
object GenericEqK:
  def contForm[D[_ <: Int, _ <: Int] <: Int, V[_ <: Int, _ <: Int] <: Int, S <: Int] =
    summon[OblRD3[D, V, S] =:= Main[PriceModel, D, V, Cart, S]]
