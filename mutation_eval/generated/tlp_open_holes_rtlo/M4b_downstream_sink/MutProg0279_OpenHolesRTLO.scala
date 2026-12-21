package arfatect.mut.oh.M4b_downstream_sink

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0279_OpenHolesRTLO:
  type LibV1[U <: Int] <: Int = (U > (-2)) match { case true => ((U * 2) - 1); case false => ((U * 3) + 7) }
  type DownModel[M <: Int, Y <: Int] <: Int = (M, Y) match { case (397, (-5)) => 10698; case (397, (-2)) => 9847; case (397, 4) => 11249 }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = DownModel[Lib[199], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, (-5)] =:= 10698]
  val rtloCheck1 = summon[Rtlo[LibV1, (-2)] =:= 9847]
  val rtloCheck2 = summon[Rtlo[LibV1, 4] =:= 11249]
