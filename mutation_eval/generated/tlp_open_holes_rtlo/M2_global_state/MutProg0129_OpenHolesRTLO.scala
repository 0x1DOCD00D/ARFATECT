package arfatect.mut.oh.M2_global_state

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0129_OpenHolesRTLO:
  type LibV1[U <: Int] <: Int = (U > 5) match { case true => ((U * (-2)) - 9); case false => ((U * 1) + 6) }
  type PostState[M <: Int, Y <: Int, G0 <: Int, G1 <: Int] = (((M * 2) + ((G0 + M) + 5)) + ((G1 * 2) + Y)) + (Y * (-1))
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = PostState[Lib[112], Y, 42, (-30)]
  val rtloCheck0 = summon[Rtlo[LibV1, (-6)] =:= (-712)]
  val rtloCheck1 = summon[Rtlo[LibV1, 0] =:= (-712)]
  val rtloCheck2 = summon[Rtlo[LibV1, 1] =:= (-712)]
