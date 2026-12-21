package arfatect.mut.oh.M4b_downstream_sink

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0280_OpenHolesRTLO:
  type LibV1[U <: Int] = (SafeDiv[((U + 13) * 3), 3] - (-3))
  type DownModel[M <: Int, Y <: Int] <: Int = (M, Y) match { case ((-27), (-5)) => 222; case ((-27), (-2)) => 227; case ((-27), 0) => 249 }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = DownModel[Lib[(-43)], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, (-5)] =:= 222]
  val rtloCheck1 = summon[Rtlo[LibV1, (-2)] =:= 227]
  val rtloCheck2 = summon[Rtlo[LibV1, 0] =:= 249]
