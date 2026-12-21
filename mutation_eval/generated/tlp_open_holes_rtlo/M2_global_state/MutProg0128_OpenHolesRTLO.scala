package arfatect.mut.oh.M2_global_state

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0128_OpenHolesRTLO:
  type LibV1[U <: Int] = (SafeDiv[((U + 5) * 5), 2] - 7)
  type PostState[M <: Int, Y <: Int, G0 <: Int, G1 <: Int] = (((M * 2) + ((G0 + M) + 3)) + ((G1 * 1) + Y)) + (Y * 2)
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = PostState[Lib[(-1449)], Y, 39, 1541]
  val rtloCheck0 = summon[Rtlo[LibV1, (-7)] =:= (-9289)]
  val rtloCheck1 = summon[Rtlo[LibV1, 4] =:= (-9256)]
  val rtloCheck2 = summon[Rtlo[LibV1, 11] =:= (-9235)]
