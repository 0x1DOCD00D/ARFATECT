package arfatect.mut.oh.M4b_downstream_sink

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0296_OpenHolesRTLO:
  type LibV1[U <: Int] = ((SafeMod[((U * 3) + 2), 7] * 2) + 2)
  type DownModel[M <: Int, Y <: Int] <: Int = (M, Y) match { case (6, (-8)) => (-225); case (6, (-2)) => 511; case (6, 7) => 183 }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = DownModel[Lib[238], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, (-8)] =:= (-225)]
  val rtloCheck1 = summon[Rtlo[LibV1, (-2)] =:= 511]
  val rtloCheck2 = summon[Rtlo[LibV1, 7] =:= 183]
