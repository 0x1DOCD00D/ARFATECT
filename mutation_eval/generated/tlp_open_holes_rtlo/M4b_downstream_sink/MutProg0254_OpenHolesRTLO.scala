package arfatect.mut.oh.M4b_downstream_sink

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0254_OpenHolesRTLO:
  type LibV1[U <: Int] <: Int = (U > 1) match { case true => ((U * (-2)) - 4); case false => ((U * 3) + 5) }
  type DownModel[M <: Int, Y <: Int] <: Int = (M, Y) match { case ((-12), (-5)) => 86; case ((-12), (-2)) => (-45); case ((-12), 13) => (-580) }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = DownModel[Lib[4], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, (-5)] =:= 86]
  val rtloCheck1 = summon[Rtlo[LibV1, (-2)] =:= (-45)]
  val rtloCheck2 = summon[Rtlo[LibV1, 13] =:= (-580)]
