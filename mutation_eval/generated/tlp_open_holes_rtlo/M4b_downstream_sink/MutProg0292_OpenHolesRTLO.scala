package arfatect.mut.oh.M4b_downstream_sink

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0292_OpenHolesRTLO:
  type LibV1[U <: Int] = (SafeDiv[((U + 6) * 5), 3] - 8)
  type DownModel[M <: Int, Y <: Int] <: Int = (M, Y) match { case (188, 0) => 3649; case (188, 1) => 3653; case (188, 12) => 4041 }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = DownModel[Lib[112], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, 0] =:= 3649]
  val rtloCheck1 = summon[Rtlo[LibV1, 1] =:= 3653]
  val rtloCheck2 = summon[Rtlo[LibV1, 12] =:= 4041]
