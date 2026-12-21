package arfatect.mut.oh.M4b_downstream_sink

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0259_OpenHolesRTLO:
  type LibV1[U <: Int] <: Int = (U < 5) match { case true => (U + 9); case false => ((U < 14) match { case true => ((U * 3) - 1); case false => (SafeDiv[U, 4] + 14) }) }
  type DownModel[M <: Int, Y <: Int] <: Int = (M, Y) match { case (68, (-5)) => 1511; case (68, (-4)) => 1575; case (68, 12) => 1223 }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = DownModel[Lib[217], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, (-5)] =:= 1511]
  val rtloCheck1 = summon[Rtlo[LibV1, (-4)] =:= 1575]
  val rtloCheck2 = summon[Rtlo[LibV1, 12] =:= 1223]
