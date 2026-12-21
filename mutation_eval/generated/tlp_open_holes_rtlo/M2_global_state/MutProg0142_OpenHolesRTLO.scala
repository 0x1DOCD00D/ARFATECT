package arfatect.mut.oh.M2_global_state

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0142_OpenHolesRTLO:
  type LibV1[U <: Int] = (SafeDiv[((U + 10) * 3), 3] - 8)
  type PostState[M <: Int, Y <: Int, G0 <: Int, G1 <: Int] = (((M * 2) + ((G0 + M) + 2)) + ((G1 * 2) + Y)) + (Y * (-1))
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = PostState[Lib[(-703)], Y, 32, 769]
  val rtloCheck0 = summon[Rtlo[LibV1, (-6)] =:= (-531)]
  val rtloCheck1 = summon[Rtlo[LibV1, (-5)] =:= (-531)]
  val rtloCheck2 = summon[Rtlo[LibV1, (-2)] =:= (-531)]
