package arfatect.mut.oh.M2_global_state

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0139_OpenHolesRTLO:
  type LibV1[U <: Int] <: Int = (U < 3) match { case true => (U + 2); case false => ((U < 21) match { case true => ((U * 2) - 3); case false => (SafeDiv[U, 3] + 11) }) }
  type PostState[M <: Int, Y <: Int, G0 <: Int, G1 <: Int] = (((M * 3) + ((G0 + M) + 4)) + ((G1 * 2) + Y)) + (Y * (-1))
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = PostState[Lib[75], Y, 34, (-15)]
  val rtloCheck0 = summon[Rtlo[LibV1, 5] =:= 152]
  val rtloCheck1 = summon[Rtlo[LibV1, 6] =:= 152]
  val rtloCheck2 = summon[Rtlo[LibV1, 12] =:= 152]
