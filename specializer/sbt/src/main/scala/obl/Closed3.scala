package obl
import client.Client.*
import lib.Pricing
object Closed3:
  val closed = summon[Main[PriceModel, Pricing.Discount, Pricing.Voucher, Cart, 40] =:= true]
