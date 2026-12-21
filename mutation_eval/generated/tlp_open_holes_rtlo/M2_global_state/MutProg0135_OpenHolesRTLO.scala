package arfatect.mut.oh.M2_global_state

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0135_OpenHolesRTLO:
  type LibV1[U <: Int] = ((SafeMod[((U * 3) + 1), 7] * 3) + (-4))
  type PostState[M <: Int, Y <: Int, G0 <: Int, G1 <: Int] = (((M * 3) + ((G0 + M) + 4)) + ((G1 * 1) + Y)) + (Y * (-1))
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = PostState[Lib[184], Y, 82, (-35)]
  val rtloCheck0 = summon[Rtlo[LibV1, 4] =:= 35]
  val rtloCheck1 = summon[Rtlo[LibV1, 5] =:= 35]
  val rtloCheck2 = summon[Rtlo[LibV1, 6] =:= 35]
