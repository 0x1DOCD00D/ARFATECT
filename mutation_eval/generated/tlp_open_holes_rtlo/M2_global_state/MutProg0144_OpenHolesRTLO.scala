package arfatect.mut.oh.M2_global_state

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0144_OpenHolesRTLO:
  type LibV1[U <: Int] <: Int = (U < 3) match { case true => (U + 9); case false => ((U < 17) match { case true => ((U * 3) - 6); case false => (SafeDiv[U, 4] + 4) }) }
  type PostState[M <: Int, Y <: Int, G0 <: Int, G1 <: Int] = (((M * 2) + ((G0 + M) + 6)) + ((G1 * 2) + Y)) + (Y * (-1))
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = PostState[Lib[117], Y, 51, (-16)]
  val rtloCheck0 = summon[Rtlo[LibV1, (-7)] =:= 124]
  val rtloCheck1 = summon[Rtlo[LibV1, (-2)] =:= 124]
  val rtloCheck2 = summon[Rtlo[LibV1, 13] =:= 124]
