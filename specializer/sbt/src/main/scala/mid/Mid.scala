package mid
import client.Client.*
import lib.Pricing
// an intermediate alias: its text never changes, its meaning depends on the library
object Mid:
  type NetV[S <: Int] = Net[Pricing.Discount, Pricing.Voucher, S]
