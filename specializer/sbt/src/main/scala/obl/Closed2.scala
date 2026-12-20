package obl
import client.Client.*
import lib.Pricing
object Closed2:
  val closed = summon[Main[PriceModel, Pricing.Discount, Pricing.Voucher, Cart, 30] =:= true]
