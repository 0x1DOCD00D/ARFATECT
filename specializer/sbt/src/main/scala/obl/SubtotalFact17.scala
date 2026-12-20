package obl
import client.Client.*
object SubtotalFact17:
  val fact = summon[Subtotal[PriceModel, (("A", 18), ("B", 0), ("C", 37))] =:= 1280]
