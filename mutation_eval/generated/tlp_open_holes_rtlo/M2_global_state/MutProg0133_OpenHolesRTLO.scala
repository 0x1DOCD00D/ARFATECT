package arfatect.mut.oh.M2_global_state

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0133_OpenHolesRTLO:
  type LibV1[U <: Int] <: Int = (U < 6) match { case true => (U + 9); case false => ((U < 21) match { case true => ((U * 2) - 5); case false => (SafeDiv[U, 3] + 10) }) }
  type PostState[M <: Int, Y <: Int, G0 <: Int, G1 <: Int] = (((M * 2) + ((G0 + M) + 6)) + ((G1 * 1) + Y)) + (Y * 1)
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = PostState[Lib[97], Y, 39, (-19)]
  val rtloCheck0 = summon[Rtlo[LibV1, (-3)] =:= 146]
  val rtloCheck1 = summon[Rtlo[LibV1, 6] =:= 164]
  val rtloCheck2 = summon[Rtlo[LibV1, 15] =:= 182]
