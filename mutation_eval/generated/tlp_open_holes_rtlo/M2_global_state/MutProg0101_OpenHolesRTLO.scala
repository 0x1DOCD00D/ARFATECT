package arfatect.mut.oh.M2_global_state

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0101_OpenHolesRTLO:
  type LibV1[U <: Int] <: Int = (U < 2) match { case true => (U + 7); case false => ((U < 20) match { case true => ((U * 3) - 5); case false => (SafeDiv[U, 4] + 14) }) }
  type PostState[M <: Int, Y <: Int, G0 <: Int, G1 <: Int] = (((M * 3) + ((G0 + M) + 4)) + ((G1 * 2) + Y)) + (Y * 2)
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = PostState[Lib[144], Y, 42, (-47)]
  val rtloCheck0 = summon[Rtlo[LibV1, (-5)] =:= 137]
  val rtloCheck1 = summon[Rtlo[LibV1, 13] =:= 191]
  val rtloCheck2 = summon[Rtlo[LibV1, 15] =:= 197]
