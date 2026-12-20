package obl
import client.Client.*
object SubtotalFact08:
  val fact = summon[Subtotal[PriceModel, (("A", 9), ("B", 0), ("C", 19))] =:= 650]
