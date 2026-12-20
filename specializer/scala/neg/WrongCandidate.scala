import Promoted.*
object WrongCandidate:
  val bad = summon[Residual.OblRD2[DiscountV2] =:= true]
