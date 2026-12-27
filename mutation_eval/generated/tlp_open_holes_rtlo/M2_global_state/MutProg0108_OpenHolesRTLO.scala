package arfatect.mut.oh.M2_global_state

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0108_OpenHolesRTLO:
  type LibV1[U <: Int] <: Int = (U < 4) match { case true => (U + 2); case false => ((U < 11) match { case true => ((U * 2) - 6); case false => (SafeDiv[U, 4] + 3) }) }
  type PostState[M <: Int, Y <: Int, G0 <: Int, G1 <: Int] = (((M * 3) + ((G0 + M) + 2)) + ((G1 * 1) + Y)) + (Y * (-1))
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = PostState[Lib[(-8)], Y, 22, 51]
  val rtloCheck0 = summon[Rtlo[LibV1, 2] =:= 51]
  val rtloCheck1 = summon[Rtlo[LibV1, 7] =:= 51]
  val rtloCheck2 = summon[Rtlo[LibV1, 13] =:= 51]
