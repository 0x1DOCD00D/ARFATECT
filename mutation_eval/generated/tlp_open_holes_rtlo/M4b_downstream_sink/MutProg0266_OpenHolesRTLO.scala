package arfatect.mut.oh.M4b_downstream_sink

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0266_OpenHolesRTLO:
  type LibV1[U <: Int] <: Int = (U > 5) match { case true => ((U * 2) - 11); case false => ((U * 2) + 10) }
  type DownModel[M <: Int, Y <: Int] <: Int = (M, Y) match { case ((-50), 4) => (-175); case ((-50), 5) => (-216); case ((-50), 13) => (-32) }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = DownModel[Lib[(-30)], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, 4] =:= (-175)]
  val rtloCheck1 = summon[Rtlo[LibV1, 5] =:= (-216)]
  val rtloCheck2 = summon[Rtlo[LibV1, 13] =:= (-32)]
