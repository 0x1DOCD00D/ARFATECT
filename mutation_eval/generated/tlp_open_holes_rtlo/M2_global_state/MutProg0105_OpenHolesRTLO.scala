package arfatect.mut.oh.M2_global_state

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0105_OpenHolesRTLO:
  type LibV1[U <: Int] = ((SafeMod[((U * 2) + 3), 7] * 2) + (-1))
  type PostState[M <: Int, Y <: Int, G0 <: Int, G1 <: Int] = (((M * 3) + ((G0 + M) + 3)) + ((G1 * 2) + Y)) + (Y * (-1))
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = PostState[Lib[528], Y, 78, (-378)]
  val rtloCheck0 = summon[Rtlo[LibV1, (-6)] =:= (-663)]
  val rtloCheck1 = summon[Rtlo[LibV1, (-3)] =:= (-663)]
  val rtloCheck2 = summon[Rtlo[LibV1, 6] =:= (-663)]
