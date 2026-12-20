package obl
import client.Client.*
object SubtotalFact03:
  val fact = summon[Subtotal[PriceModel, (("A", 4), ("B", 0), ("C", 9))] =:= 300]
