package obl
import client.Client.*
object SubtotalFact04:
  val fact = summon[Subtotal[PriceModel, (("A", 5), ("B", 0), ("C", 11))] =:= 370]
