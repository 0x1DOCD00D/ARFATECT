package arfatect.mut.oh.M2_global_state

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0122_OpenHolesRTLO:
  type LibV1[U <: Int] = ((SafeMod[((U * 5) + 8), 5] * 3) + 5)
  type PostState[M <: Int, Y <: Int, G0 <: Int, G1 <: Int] = (((M * 2) + ((G0 + M) + 3)) + ((G1 * 2) + Y)) + (Y * 1)
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = PostState[Lib[103], Y, 52, (-9)]
  val rtloCheck0 = summon[Rtlo[LibV1, (-7)] =:= 65]
  val rtloCheck1 = summon[Rtlo[LibV1, 11] =:= 101]
  val rtloCheck2 = summon[Rtlo[LibV1, 14] =:= 107]
