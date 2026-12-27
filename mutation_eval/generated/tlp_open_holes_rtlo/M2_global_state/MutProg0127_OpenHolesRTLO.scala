package arfatect.mut.oh.M2_global_state

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0127_OpenHolesRTLO:
  type LibV1[U <: Int] = ((SafeMod[((U * 3) + 4), 11] * 4) + 0)
  type PostState[M <: Int, Y <: Int, G0 <: Int, G1 <: Int] = (((M * 2) + ((G0 + M) + 5)) + ((G1 * 1) + Y)) + (Y * 2)
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = PostState[Lib[(-1330)], Y, 36, 1412]
  val rtloCheck0 = summon[Rtlo[LibV1, (-6)] =:= 1387]
  val rtloCheck1 = summon[Rtlo[LibV1, 11] =:= 1438]
  val rtloCheck2 = summon[Rtlo[LibV1, 15] =:= 1450]
