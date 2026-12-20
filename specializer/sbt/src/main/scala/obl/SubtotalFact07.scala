package obl
import client.Client.*
object SubtotalFact07:
  val fact = summon[Subtotal[PriceModel, (("A", 8), ("B", 0), ("C", 17))] =:= 580]
