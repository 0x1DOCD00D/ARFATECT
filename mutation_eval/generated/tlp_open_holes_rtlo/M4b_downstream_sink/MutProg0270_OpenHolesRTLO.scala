package arfatect.mut.oh.M4b_downstream_sink

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0270_OpenHolesRTLO:
  type LibV1[U <: Int] <: Int = (U < 5) match { case true => (U + 7); case false => ((U < 16) match { case true => ((U * 2) - 7); case false => (SafeDiv[U, 2] + 11) }) }
  type DownModel[M <: Int, Y <: Int] <: Int = (M, Y) match { case (89, (-4)) => 5021; case (89, 0) => 4837; case (89, 2) => 5077 }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = DownModel[Lib[157], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, (-4)] =:= 5021]
  val rtloCheck1 = summon[Rtlo[LibV1, 0] =:= 4837]
  val rtloCheck2 = summon[Rtlo[LibV1, 2] =:= 5077]
