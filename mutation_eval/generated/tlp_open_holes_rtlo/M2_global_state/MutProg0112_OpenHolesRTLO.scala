package arfatect.mut.oh.M2_global_state

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0112_OpenHolesRTLO:
  type LibV1[U <: Int] <: Int = (U < 1) match { case true => (U + 10); case false => ((U < 18) match { case true => ((U * 2) - 2); case false => (SafeDiv[U, 4] + 12) }) }
  type PostState[M <: Int, Y <: Int, G0 <: Int, G1 <: Int] = (((M * 3) + ((G0 + M) + 3)) + ((G1 * 1) + Y)) + (Y * 2)
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = PostState[Lib[153], Y, 66, (-43)]
  val rtloCheck0 = summon[Rtlo[LibV1, 3] =:= 235]
  val rtloCheck1 = summon[Rtlo[LibV1, 7] =:= 247]
  val rtloCheck2 = summon[Rtlo[LibV1, 9] =:= 253]
