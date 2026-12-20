package obl
import client.Client.*
object SubtotalFact12:
  val fact = summon[Subtotal[PriceModel, (("A", 13), ("B", 0), ("C", 27))] =:= 930]
