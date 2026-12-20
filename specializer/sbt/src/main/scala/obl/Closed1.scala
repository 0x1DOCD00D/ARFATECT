package obl
import client.Client.*
import lib.Pricing
object Closed1:
  val closed = summon[Main[PriceModel, Pricing.Discount, Pricing.Voucher, Cart, 10] =:= true]
