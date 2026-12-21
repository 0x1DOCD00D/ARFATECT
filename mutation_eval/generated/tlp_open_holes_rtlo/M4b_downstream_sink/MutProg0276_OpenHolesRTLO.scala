package arfatect.mut.oh.M4b_downstream_sink

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0276_OpenHolesRTLO:
  type LibV1[U <: Int] = (SafeDiv[((U + 2) * 5), 2] - 4)
  type DownModel[M <: Int, Y <: Int] <: Int = (M, Y) match { case (303, (-8)) => 9335; case (303, (-7)) => 9668; case (303, 11) => 9250 }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = DownModel[Lib[121], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, (-8)] =:= 9335]
  val rtloCheck1 = summon[Rtlo[LibV1, (-7)] =:= 9668]
  val rtloCheck2 = summon[Rtlo[LibV1, 11] =:= 9250]
