package arfatect.mut.oh.M4b_downstream_sink

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0264_OpenHolesRTLO:
  type LibV1[U <: Int] <: Int = (U < (-4)) match { case true => (U + 3); case false => ((U < 10) match { case true => ((U * 2) - 3); case false => (SafeDiv[U, 3] + 13) }) }
  type DownModel[M <: Int, Y <: Int] <: Int = (M, Y) match { case (43, (-7)) => 3490; case (43, (-6)) => 3433; case (43, 13) => 2430 }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = DownModel[Lib[90], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, (-7)] =:= 3490]
  val rtloCheck1 = summon[Rtlo[LibV1, (-6)] =:= 3433]
  val rtloCheck2 = summon[Rtlo[LibV1, 13] =:= 2430]
