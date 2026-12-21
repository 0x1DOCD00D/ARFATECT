package arfatect.mut.oh.M4b_downstream_sink

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0273_OpenHolesRTLO:
  type LibV1[U <: Int] <: Int = (U < 6) match { case true => (U + 4); case false => ((U < 12) match { case true => ((U * 2) - 5); case false => (SafeDiv[U, 4] + 14) }) }
  type DownModel[M <: Int, Y <: Int] <: Int = (M, Y) match { case (54, (-7)) => 1727; case (54, 6) => 1298; case (54, 13) => 1371 }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = DownModel[Lib[160], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, (-7)] =:= 1727]
  val rtloCheck1 = summon[Rtlo[LibV1, 6] =:= 1298]
  val rtloCheck2 = summon[Rtlo[LibV1, 13] =:= 1371]
