package arfatect.mut.oh.M4b_downstream_sink

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0288_OpenHolesRTLO:
  type LibV1[U <: Int] = (SafeDiv[((U + 3) * 4), 2] - 8)
  type DownModel[M <: Int, Y <: Int] <: Int = (M, Y) match { case ((-268), (-8)) => 3810; case ((-268), 0) => 4442; case ((-268), 4) => 4510 }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = DownModel[Lib[(-133)], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, (-8)] =:= 3810]
  val rtloCheck1 = summon[Rtlo[LibV1, 0] =:= 4442]
  val rtloCheck2 = summon[Rtlo[LibV1, 4] =:= 4510]
