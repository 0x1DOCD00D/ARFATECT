package obl
import client.Client.*
object SubtotalFact15:
  val fact = summon[Subtotal[PriceModel, (("A", 16), ("B", 0), ("C", 33))] =:= 1140]
