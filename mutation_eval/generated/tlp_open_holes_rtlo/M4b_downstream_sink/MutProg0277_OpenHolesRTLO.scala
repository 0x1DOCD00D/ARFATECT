package arfatect.mut.oh.M4b_downstream_sink

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0277_OpenHolesRTLO:
  type LibV1[U <: Int] = ((SafeMod[((U * 5) + 9), 7] * 3) + 10)
  type DownModel[M <: Int, Y <: Int] <: Int = (M, Y) match { case (10, (-6)) => 1065; case (10, 1) => 743; case (10, 3) => 643 }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = DownModel[Lib[253], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, (-6)] =:= 1065]
  val rtloCheck1 = summon[Rtlo[LibV1, 1] =:= 743]
  val rtloCheck2 = summon[Rtlo[LibV1, 3] =:= 643]
