package obl
import client.Client.*
object SubtotalFact16:
  val fact = summon[Subtotal[PriceModel, (("A", 17), ("B", 0), ("C", 35))] =:= 1210]
