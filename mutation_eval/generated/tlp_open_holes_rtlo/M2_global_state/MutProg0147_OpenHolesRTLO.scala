package arfatect.mut.oh.M2_global_state

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0147_OpenHolesRTLO:
  type LibV1[U <: Int] = ((SafeMod[((U * 2) + 3), 9] * 3) + (-1))
  type PostState[M <: Int, Y <: Int, G0 <: Int, G1 <: Int] = (((M * 2) + ((G0 + M) + 2)) + ((G1 * 2) + Y)) + (Y * 2)
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = PostState[Lib[72], Y, 37, (-20)]
  val rtloCheck0 = summon[Rtlo[LibV1, 7] =:= 44]
  val rtloCheck1 = summon[Rtlo[LibV1, 8] =:= 47]
  val rtloCheck2 = summon[Rtlo[LibV1, 15] =:= 68]
