package arfatect.mut.oh.M2_global_state

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0124_OpenHolesRTLO:
  type LibV1[U <: Int] = (SafeDiv[((U + 6) * 3), 2] - 5)
  type PostState[M <: Int, Y <: Int, G0 <: Int, G1 <: Int] = (((M * 2) + ((G0 + M) + 6)) + ((G1 * 1) + Y)) + (Y * (-1))
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = PostState[Lib[117], Y, 63, (-9)]
  val rtloCheck0 = summon[Rtlo[LibV1, (-7)] =:= 597]
  val rtloCheck1 = summon[Rtlo[LibV1, (-2)] =:= 597]
  val rtloCheck2 = summon[Rtlo[LibV1, 7] =:= 597]
