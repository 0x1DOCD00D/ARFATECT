package arfatect.mut.oh.M2_global_state

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0123_OpenHolesRTLO:
  type LibV1[U <: Int] = (SafeDiv[((U + 6) * 3), 2] - (-4))
  type PostState[M <: Int, Y <: Int, G0 <: Int, G1 <: Int] = (((M * 2) + ((G0 + M) + 1)) + ((G1 * 2) + Y)) + (Y * 1)
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = PostState[Lib[1631], Y, 60, (-1531)]
  val rtloCheck0 = summon[Rtlo[LibV1, (-5)] =:= 4366]
  val rtloCheck1 = summon[Rtlo[LibV1, 10] =:= 4396]
  val rtloCheck2 = summon[Rtlo[LibV1, 12] =:= 4400]
