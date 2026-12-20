import Promoted.*
object UnmodeledPoint:
  val bad = summon[Subtotal[PriceModel, (("D", 1) *: EmptyTuple)] =:= 0]
