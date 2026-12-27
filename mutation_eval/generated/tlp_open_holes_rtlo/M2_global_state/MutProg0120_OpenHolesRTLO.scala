package arfatect.mut.oh.M2_global_state

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0120_OpenHolesRTLO:
  type LibV1[U <: Int] = (SafeDiv[((U + 7) * 5), 3] - (-4))
  type PostState[M <: Int, Y <: Int, G0 <: Int, G1 <: Int] = (((M * 2) + ((G0 + M) + 3)) + ((G1 * 2) + Y)) + (Y * 1)
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = PostState[Lib[(-11142)], Y, 58, 11265]
  val rtloCheck0 = summon[Rtlo[LibV1, 7] =:= (-33057)]
  val rtloCheck1 = summon[Rtlo[LibV1, 8] =:= (-33055)]
  val rtloCheck2 = summon[Rtlo[LibV1, 15] =:= (-33041)]
