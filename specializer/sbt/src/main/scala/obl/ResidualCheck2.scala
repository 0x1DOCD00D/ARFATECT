package obl
import lib.Pricing
object ResidualCheck2:
  val rd2 = summon[res.Residual.OblRD2[Pricing.Discount] =:= true]
