package arfatect.mut.oh.M4b_downstream_sink

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0260_OpenHolesRTLO:
  type LibV1[U <: Int] <: Int = (U > 0) match { case true => ((U * 3) - 4); case false => ((U * 1) + 1) }
  type DownModel[M <: Int, Y <: Int] <: Int = (M, Y) match { case (104, 0) => 5636; case (104, 13) => 5108; case (104, 15) => 5092 }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = DownModel[Lib[36], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, 0] =:= 5636]
  val rtloCheck1 = summon[Rtlo[LibV1, 13] =:= 5108]
  val rtloCheck2 = summon[Rtlo[LibV1, 15] =:= 5092]
