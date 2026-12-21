package arfatect.mut.oh.M2_global_state

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0118_OpenHolesRTLO:
  type LibV1[U <: Int] <: Int = (U < 4) match { case true => (U + 7); case false => ((U < 11) match { case true => ((U * 2) - 8); case false => (SafeDiv[U, 3] + 9) }) }
  type PostState[M <: Int, Y <: Int, G0 <: Int, G1 <: Int] = (((M * 3) + ((G0 + M) + 3)) + ((G1 * 2) + Y)) + (Y * 1)
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = PostState[Lib[(-1633)], Y, 82, 1794]
  val rtloCheck0 = summon[Rtlo[LibV1, (-3)] =:= (-2837)]
  val rtloCheck1 = summon[Rtlo[LibV1, (-1)] =:= (-2833)]
  val rtloCheck2 = summon[Rtlo[LibV1, 5] =:= (-2821)]
