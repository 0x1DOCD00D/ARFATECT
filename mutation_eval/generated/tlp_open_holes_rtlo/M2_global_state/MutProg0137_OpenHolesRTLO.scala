package arfatect.mut.oh.M2_global_state

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0137_OpenHolesRTLO:
  type LibV1[U <: Int] = (SafeDiv[((U + 10) * 4), 2] - (-1))
  type PostState[M <: Int, Y <: Int, G0 <: Int, G1 <: Int] = (((M * 2) + ((G0 + M) + 4)) + ((G1 * 2) + Y)) + (Y * 2)
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = PostState[Lib[192], Y, 73, (-39)]
  val rtloCheck0 = summon[Rtlo[LibV1, (-8)] =:= 1190]
  val rtloCheck1 = summon[Rtlo[LibV1, (-2)] =:= 1208]
  val rtloCheck2 = summon[Rtlo[LibV1, 14] =:= 1256]
