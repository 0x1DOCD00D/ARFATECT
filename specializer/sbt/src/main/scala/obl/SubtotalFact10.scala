package obl
import client.Client.*
object SubtotalFact10:
  val fact = summon[Subtotal[PriceModel, (("A", 11), ("B", 0), ("C", 23))] =:= 790]
