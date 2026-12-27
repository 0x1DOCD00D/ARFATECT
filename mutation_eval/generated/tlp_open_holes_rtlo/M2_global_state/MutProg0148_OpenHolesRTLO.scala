package arfatect.mut.oh.M2_global_state

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0148_OpenHolesRTLO:
  type LibV1[U <: Int] = (SafeDiv[((U + 8) * 3), 2] - 7)
  type PostState[M <: Int, Y <: Int, G0 <: Int, G1 <: Int] = (((M * 3) + ((G0 + M) + 5)) + ((G1 * 2) + Y)) + (Y * (-1))
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = PostState[Lib[105], Y, 32, (-43)]
  val rtloCheck0 = summon[Rtlo[LibV1, 5] =:= 599]
  val rtloCheck1 = summon[Rtlo[LibV1, 6] =:= 599]
  val rtloCheck2 = summon[Rtlo[LibV1, 9] =:= 599]
