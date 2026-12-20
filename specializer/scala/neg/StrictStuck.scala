import Strict.*
object StrictStuck:
  val bad = summon[MainV[ValidateV2, DiscountV1, 1000] =:= true]
