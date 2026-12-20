package obl
import client.Client.*
object SubtotalFact01:
  val fact = summon[Subtotal[PriceModel, (("A", 2), ("B", 0), ("C", 5))] =:= 160]
