package arfatect.mut.oh.M2_global_state

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0106_OpenHolesRTLO:
  type LibV1[U <: Int] = ((SafeMod[((U * 2) + 3), 7] * 2) + (-6))
  type PostState[M <: Int, Y <: Int, G0 <: Int, G1 <: Int] = (((M * 2) + ((G0 + M) + 2)) + ((G1 * 1) + Y)) + (Y * (-1))
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = PostState[Lib[808], Y, 26, (-762)]
  val rtloCheck0 = summon[Rtlo[LibV1, (-7)] =:= (-740)]
  val rtloCheck1 = summon[Rtlo[LibV1, 1] =:= (-740)]
  val rtloCheck2 = summon[Rtlo[LibV1, 12] =:= (-740)]
