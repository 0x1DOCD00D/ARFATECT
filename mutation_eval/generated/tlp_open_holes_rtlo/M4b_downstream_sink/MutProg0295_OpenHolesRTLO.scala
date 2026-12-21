package arfatect.mut.oh.M4b_downstream_sink

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0295_OpenHolesRTLO:
  type LibV1[U <: Int] <: Int = (U < (-4)) match { case true => (U + 9); case false => ((U < 5) match { case true => ((U * 2) - 8); case false => (SafeDiv[U, 2] + 7) }) }
  type DownModel[M <: Int, Y <: Int] <: Int = (M, Y) match { case (103, 0) => 4741; case (103, 5) => 4389; case (103, 7) => 4445 }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = DownModel[Lib[192], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, 0] =:= 4741]
  val rtloCheck1 = summon[Rtlo[LibV1, 5] =:= 4389]
  val rtloCheck2 = summon[Rtlo[LibV1, 7] =:= 4445]
