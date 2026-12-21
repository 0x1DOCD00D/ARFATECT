package arfatect.mut.oh.M4b_downstream_sink

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0285_OpenHolesRTLO:
  type LibV1[U <: Int] <: Int = (U > 17) match { case true => ((U * 2) - 3); case false => ((U * 1) + 12) }
  type DownModel[M <: Int, Y <: Int] <: Int = (M, Y) match { case ((-19), (-8)) => 93; case ((-19), (-6)) => 115; case ((-19), 9) => 304 }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = DownModel[Lib[(-31)], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, (-8)] =:= 93]
  val rtloCheck1 = summon[Rtlo[LibV1, (-6)] =:= 115]
  val rtloCheck2 = summon[Rtlo[LibV1, 9] =:= 304]
