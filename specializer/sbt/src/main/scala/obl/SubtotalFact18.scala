package obl
import client.Client.*
object SubtotalFact18:
  val fact = summon[Subtotal[PriceModel, (("A", 19), ("B", 0), ("C", 39))] =:= 1350]
