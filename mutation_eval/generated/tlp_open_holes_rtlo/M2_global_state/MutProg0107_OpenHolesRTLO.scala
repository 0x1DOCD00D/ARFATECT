package arfatect.mut.oh.M2_global_state

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0107_OpenHolesRTLO:
  type LibV1[U <: Int] <: Int = (U < (-1)) match { case true => (U + 7); case false => ((U < 9) match { case true => ((U * 2) - 7); case false => (SafeDiv[U, 2] + 4) }) }
  type PostState[M <: Int, Y <: Int, G0 <: Int, G1 <: Int] = (((M * 2) + ((G0 + M) + 6)) + ((G1 * 1) + Y)) + (Y * (-1))
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = PostState[Lib[(-1714)], Y, 38, 1794]
  val rtloCheck0 = summon[Rtlo[LibV1, (-1)] =:= (-3283)]
  val rtloCheck1 = summon[Rtlo[LibV1, 6] =:= (-3283)]
  val rtloCheck2 = summon[Rtlo[LibV1, 8] =:= (-3283)]
