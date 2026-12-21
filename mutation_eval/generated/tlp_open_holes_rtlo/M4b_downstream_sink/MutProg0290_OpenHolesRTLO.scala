package arfatect.mut.oh.M4b_downstream_sink

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0290_OpenHolesRTLO:
  type LibV1[U <: Int] <: Int = (U < 6) match { case true => (U + 3); case false => ((U < 22) match { case true => ((U * 2) - 2); case false => (SafeDiv[U, 4] + 11) }) }
  type DownModel[M <: Int, Y <: Int] <: Int = (M, Y) match { case (47, 8) => 796; case (47, 11) => 888; case (47, 13) => 768 }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = DownModel[Lib[146], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, 8] =:= 796]
  val rtloCheck1 = summon[Rtlo[LibV1, 11] =:= 888]
  val rtloCheck2 = summon[Rtlo[LibV1, 13] =:= 768]
