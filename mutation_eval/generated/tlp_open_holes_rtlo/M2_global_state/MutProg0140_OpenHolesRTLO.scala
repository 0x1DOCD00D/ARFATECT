package arfatect.mut.oh.M2_global_state

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0140_OpenHolesRTLO:
  type LibV1[U <: Int] = (SafeDiv[((U + 5) * 5), 3] - (-3))
  type PostState[M <: Int, Y <: Int, G0 <: Int, G1 <: Int] = (((M * 2) + ((G0 + M) + 1)) + ((G1 * 2) + Y)) + (Y * 1)
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = PostState[Lib[60], Y, 37, (-13)]
  val rtloCheck0 = summon[Rtlo[LibV1, 0] =:= 345]
  val rtloCheck1 = summon[Rtlo[LibV1, 5] =:= 355]
  val rtloCheck2 = summon[Rtlo[LibV1, 7] =:= 359]
