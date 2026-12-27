package arfatect.mut.oh.M2_global_state

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0146_OpenHolesRTLO:
  type LibV1[U <: Int] = ((SafeMod[((U * 2) + 4), 11] * 2) + 10)
  type PostState[M <: Int, Y <: Int, G0 <: Int, G1 <: Int] = (((M * 2) + ((G0 + M) + 2)) + ((G1 * 1) + Y)) + (Y * (-1))
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = PostState[Lib[(-18309)], Y, 64, 18434]
  val rtloCheck0 = summon[Rtlo[LibV1, (-2)] =:= 18494]
  val rtloCheck1 = summon[Rtlo[LibV1, 8] =:= 18494]
  val rtloCheck2 = summon[Rtlo[LibV1, 10] =:= 18494]
