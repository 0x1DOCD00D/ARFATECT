package obl
import client.Client.*
object SubtotalFact02:
  val fact = summon[Subtotal[PriceModel, (("A", 3), ("B", 0), ("C", 7))] =:= 230]
