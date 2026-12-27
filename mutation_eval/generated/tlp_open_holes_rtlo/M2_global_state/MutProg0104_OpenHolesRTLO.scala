package arfatect.mut.oh.M2_global_state

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0104_OpenHolesRTLO:
  type LibV1[U <: Int] <: Int = (U < (-2)) match { case true => (U + 7); case false => ((U < 3) match { case true => ((U * 2) - 3); case false => (SafeDiv[U, 3] + 12) }) }
  type PostState[M <: Int, Y <: Int, G0 <: Int, G1 <: Int] = (((M * 3) + ((G0 + M) + 5)) + ((G1 * 1) + Y)) + (Y * 1)
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = PostState[Lib[(-3969)], Y, 61, 4102]
  val rtloCheck0 = summon[Rtlo[LibV1, (-4)] =:= (-11688)]
  val rtloCheck1 = summon[Rtlo[LibV1, 7] =:= (-11666)]
  val rtloCheck2 = summon[Rtlo[LibV1, 15] =:= (-11650)]
