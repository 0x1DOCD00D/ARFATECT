package arfatect.mut.oh.M4b_downstream_sink

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0271_OpenHolesRTLO:
  type LibV1[U <: Int] = ((SafeMod[((U * 2) + 9), 11] * 2) + (-2))
  type DownModel[M <: Int, Y <: Int] <: Int = (M, Y) match { case (14, (-1)) => 618; case (14, 3) => 518; case (14, 14) => 215 }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = DownModel[Lib[104], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, (-1)] =:= 618]
  val rtloCheck1 = summon[Rtlo[LibV1, 3] =:= 518]
  val rtloCheck2 = summon[Rtlo[LibV1, 14] =:= 215]
