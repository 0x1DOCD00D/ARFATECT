package arfatect.mut.oh.M2_global_state

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0110_OpenHolesRTLO:
  type LibV1[U <: Int] <: Int = (U < 4) match { case true => (U + 7); case false => ((U < 21) match { case true => ((U * 2) - 9); case false => (SafeDiv[U, 4] + 9) }) }
  type PostState[M <: Int, Y <: Int, G0 <: Int, G1 <: Int] = (((M * 2) + ((G0 + M) + 2)) + ((G1 * 2) + Y)) + (Y * 1)
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = PostState[Lib[51], Y, 61, 70]
  val rtloCheck0 = summon[Rtlo[LibV1, (-7)] =:= 252]
  val rtloCheck1 = summon[Rtlo[LibV1, (-6)] =:= 254]
  val rtloCheck2 = summon[Rtlo[LibV1, 6] =:= 278]
