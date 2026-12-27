package arfatect.mut.oh.M2_global_state

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0130_OpenHolesRTLO:
  type LibV1[U <: Int] <: Int = (U < 5) match { case true => (U + 2); case false => ((U < 15) match { case true => ((U * 3) - 5); case false => (SafeDiv[U, 3] + 11) }) }
  type PostState[M <: Int, Y <: Int, G0 <: Int, G1 <: Int] = (((M * 3) + ((G0 + M) + 2)) + ((G1 * 1) + Y)) + (Y * 1)
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = PostState[Lib[162], Y, 73, 4]
  val rtloCheck0 = summon[Rtlo[LibV1, 0] =:= 339]
  val rtloCheck1 = summon[Rtlo[LibV1, 11] =:= 361]
  val rtloCheck2 = summon[Rtlo[LibV1, 12] =:= 363]
