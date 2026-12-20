package obl
import client.Client.*
object SubtotalFact06:
  val fact = summon[Subtotal[PriceModel, (("A", 7), ("B", 0), ("C", 15))] =:= 510]
