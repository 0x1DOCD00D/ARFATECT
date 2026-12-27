package arfatect.mut.oh.M4b_downstream_sink

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0287_OpenHolesRTLO:
  type LibV1[U <: Int] <: Int = (U < 4) match { case true => (U + 7); case false => ((U < 22) match { case true => ((U * 2) - 9); case false => (SafeDiv[U, 2] + 7) }) }
  type DownModel[M <: Int, Y <: Int] <: Int = (M, Y) match { case (17, (-8)) => 1480; case (17, (-4)) => 1312; case (17, 4) => 944 }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = DownModel[Lib[13], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, (-8)] =:= 1480]
  val rtloCheck1 = summon[Rtlo[LibV1, (-4)] =:= 1312]
  val rtloCheck2 = summon[Rtlo[LibV1, 4] =:= 944]
