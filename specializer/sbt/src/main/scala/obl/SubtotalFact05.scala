package obl
import client.Client.*
object SubtotalFact05:
  val fact = summon[Subtotal[PriceModel, (("A", 6), ("B", 0), ("C", 13))] =:= 440]
