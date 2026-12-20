package obl
import client.Client.*
object SubtotalFact09:
  val fact = summon[Subtotal[PriceModel, (("A", 10), ("B", 0), ("C", 21))] =:= 720]
