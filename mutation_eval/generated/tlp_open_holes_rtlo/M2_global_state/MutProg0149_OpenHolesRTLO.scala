package arfatect.mut.oh.M2_global_state

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0149_OpenHolesRTLO:
  type LibV1[U <: Int] = (SafeDiv[((U + 13) * 3), 3] - (-1))
  type PostState[M <: Int, Y <: Int, G0 <: Int, G1 <: Int] = (((M * 2) + ((G0 + M) + 6)) + ((G1 * 1) + Y)) + (Y * 2)
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = PostState[Lib[783], Y, 10, (-764)]
  val rtloCheck0 = summon[Rtlo[LibV1, (-5)] =:= 1628]
  val rtloCheck1 = summon[Rtlo[LibV1, 8] =:= 1667]
  val rtloCheck2 = summon[Rtlo[LibV1, 9] =:= 1670]
