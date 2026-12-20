package obl
import client.Client.*
object SubtotalFact14:
  val fact = summon[Subtotal[PriceModel, (("A", 15), ("B", 0), ("C", 31))] =:= 1070]
