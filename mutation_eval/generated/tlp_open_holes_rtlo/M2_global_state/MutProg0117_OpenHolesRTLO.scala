package arfatect.mut.oh.M2_global_state

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0117_OpenHolesRTLO:
  type LibV1[U <: Int] = (SafeDiv[((U + 10) * 5), 3] - (-3))
  type PostState[M <: Int, Y <: Int, G0 <: Int, G1 <: Int] = (((M * 3) + ((G0 + M) + 5)) + ((G1 * 2) + Y)) + (Y * (-1))
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = PostState[Lib[(-2998)], Y, 33, 3076]
  val rtloCheck0 = summon[Rtlo[LibV1, (-4)] =:= (-13718)]
  val rtloCheck1 = summon[Rtlo[LibV1, 0] =:= (-13718)]
  val rtloCheck2 = summon[Rtlo[LibV1, 3] =:= (-13718)]
