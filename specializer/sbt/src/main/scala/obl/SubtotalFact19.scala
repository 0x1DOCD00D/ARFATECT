package obl
import client.Client.*
object SubtotalFact19:
  val fact = summon[Subtotal[PriceModel, (("A", 20), ("B", 0), ("C", 41))] =:= 1420]
