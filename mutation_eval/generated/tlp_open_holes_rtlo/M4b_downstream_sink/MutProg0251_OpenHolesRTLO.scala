package arfatect.mut.oh.M4b_downstream_sink

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0251_OpenHolesRTLO:
  type LibV1[U <: Int] <: Int = (U < 3) match { case true => (U + 7); case false => ((U < 8) match { case true => ((U * 2) - 3); case false => (SafeDiv[U, 4] + 14) }) }
  type DownModel[M <: Int, Y <: Int] <: Int = (M, Y) match { case (99, (-5)) => 5926; case (99, 3) => 5654; case (99, 12) => 5374 }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = DownModel[Lib[342], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, (-5)] =:= 5926]
  val rtloCheck1 = summon[Rtlo[LibV1, 3] =:= 5654]
  val rtloCheck2 = summon[Rtlo[LibV1, 12] =:= 5374]
