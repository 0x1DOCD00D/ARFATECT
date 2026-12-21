package arfatect.mut.oh.M4b_downstream_sink

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0267_OpenHolesRTLO:
  type LibV1[U <: Int] <: Int = (U < 0) match { case true => (U + 2); case false => ((U < 12) match { case true => ((U * 3) - 3); case false => (SafeDiv[U, 4] + 14) }) }
  type DownModel[M <: Int, Y <: Int] <: Int = (M, Y) match { case (47, (-7)) => 3930; case (47, 2) => 3193; case (47, 3) => 3100 }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = DownModel[Lib[134], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, (-7)] =:= 3930]
  val rtloCheck1 = summon[Rtlo[LibV1, 2] =:= 3193]
  val rtloCheck2 = summon[Rtlo[LibV1, 3] =:= 3100]
