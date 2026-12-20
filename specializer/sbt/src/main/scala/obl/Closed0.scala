package obl
import client.Client.*
import lib.Pricing
object Closed0:
  val closed = summon[Main[PriceModel, Pricing.Discount, Pricing.Voucher, Cart, 0] =:= true]
