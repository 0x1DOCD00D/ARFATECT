package obl
import client.Client.*
object SubtotalFact13:
  val fact = summon[Subtotal[PriceModel, (("A", 14), ("B", 0), ("C", 29))] =:= 1000]
