package arfatect.mut.oh.M2_global_state

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0125_OpenHolesRTLO:
  type LibV1[U <: Int] <: Int = (U < 5) match { case true => (U + 6); case false => ((U < 11) match { case true => ((U * 3) - 5); case false => (SafeDiv[U, 3] + 9) }) }
  type PostState[M <: Int, Y <: Int, G0 <: Int, G1 <: Int] = (((M * 2) + ((G0 + M) + 5)) + ((G1 * 1) + Y)) + (Y * 2)
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = PostState[Lib[47], Y, 17, (-10)]
  val rtloCheck0 = summon[Rtlo[LibV1, 0] =:= 84]
  val rtloCheck1 = summon[Rtlo[LibV1, 6] =:= 102]
  val rtloCheck2 = summon[Rtlo[LibV1, 12] =:= 120]
