package arfatect.mut.oh.M4b_downstream_sink

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0281_OpenHolesRTLO:
  type LibV1[U <: Int] <: Int = (U < 6) match { case true => (U + 9); case false => ((U < 12) match { case true => ((U * 3) - 2); case false => (SafeDiv[U, 3] + 14) }) }
  type DownModel[M <: Int, Y <: Int] <: Int = (M, Y) match { case ((-21), (-8)) => 49; case ((-21), (-1)) => 166; case ((-21), 2) => 211 }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = DownModel[Lib[(-30)], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, (-8)] =:= 49]
  val rtloCheck1 = summon[Rtlo[LibV1, (-1)] =:= 166]
  val rtloCheck2 = summon[Rtlo[LibV1, 2] =:= 211]
