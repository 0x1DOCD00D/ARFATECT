package arfatect.mut.oh.M2_global_state

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0109_OpenHolesRTLO:
  type LibV1[U <: Int] <: Int = (U > 20) match { case true => ((U * 2) - 15); case false => ((U * 3) + 1) }
  type PostState[M <: Int, Y <: Int, G0 <: Int, G1 <: Int] = (((M * 3) + ((G0 + M) + 5)) + ((G1 * 2) + Y)) + (Y * (-1))
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = PostState[Lib[115], Y, 54, (-4)]
  val rtloCheck0 = summon[Rtlo[LibV1, 4] =:= 911]
  val rtloCheck1 = summon[Rtlo[LibV1, 6] =:= 911]
  val rtloCheck2 = summon[Rtlo[LibV1, 12] =:= 911]
