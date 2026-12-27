package arfatect.mut.oh.M4b_downstream_sink

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0265_OpenHolesRTLO:
  type LibV1[U <: Int] = (SafeDiv[((U + 14) * 3), 2] - (-5))
  type DownModel[M <: Int, Y <: Int] <: Int = (M, Y) match { case (92, (-5)) => 7288; case (92, 6) => 6423; case (92, 7) => 6612 }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = DownModel[Lib[44], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, (-5)] =:= 7288]
  val rtloCheck1 = summon[Rtlo[LibV1, 6] =:= 6423]
  val rtloCheck2 = summon[Rtlo[LibV1, 7] =:= 6612]
