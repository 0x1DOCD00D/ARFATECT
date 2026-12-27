package arfatect.mut.oh.M2_global_state

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0100_OpenHolesRTLO:
  type LibV1[U <: Int] = (SafeDiv[((U + 13) * 4), 3] - 4)
  type PostState[M <: Int, Y <: Int, G0 <: Int, G1 <: Int] = (((M * 2) + ((G0 + M) + 1)) + ((G1 * 2) + Y)) + (Y * 2)
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = PostState[Lib[39], Y, 7, (-19)]
  val rtloCheck0 = summon[Rtlo[LibV1, 0] =:= 165]
  val rtloCheck1 = summon[Rtlo[LibV1, 2] =:= 171]
  val rtloCheck2 = summon[Rtlo[LibV1, 10] =:= 195]
