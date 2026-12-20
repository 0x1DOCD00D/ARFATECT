package obl
import client.Client.*
import lib.Pricing
object Closed4:
  val closed = summon[Main[PriceModel, Pricing.Discount, Pricing.Voucher, Cart, 50] =:= true]
