package obl
import client.Client.*
object SubtotalFact11:
  val fact = summon[Subtotal[PriceModel, (("A", 12), ("B", 0), ("C", 25))] =:= 860]
