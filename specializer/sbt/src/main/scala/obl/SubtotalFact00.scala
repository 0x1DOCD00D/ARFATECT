package obl
import client.Client.*
object SubtotalFact00:
  val fact = summon[Subtotal[PriceModel, (("A", 1), ("B", 0), ("C", 3))] =:= 90]
