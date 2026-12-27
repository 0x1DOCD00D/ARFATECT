package arfatect.mut.oh.M4b_downstream_sink

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0258_OpenHolesRTLO:
  type LibV1[U <: Int] <: Int = (U < (-4)) match { case true => (U + 6); case false => ((U < 10) match { case true => ((U * 2) - 4); case false => (SafeDiv[U, 3] + 11) }) }
  type DownModel[M <: Int, Y <: Int] <: Int = (M, Y) match { case (168, (-2)) => 9318; case (168, 0) => 9582; case (168, 6) => 8374 }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = DownModel[Lib[472], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, (-2)] =:= 9318]
  val rtloCheck1 = summon[Rtlo[LibV1, 0] =:= 9582]
  val rtloCheck2 = summon[Rtlo[LibV1, 6] =:= 8374]
