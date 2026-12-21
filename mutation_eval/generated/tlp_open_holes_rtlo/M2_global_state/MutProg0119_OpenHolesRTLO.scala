package arfatect.mut.oh.M2_global_state

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0119_OpenHolesRTLO:
  type LibV1[U <: Int] <: Int = (U > (-2)) match { case true => ((U * 2) - 15); case false => ((U * 1) + 6) }
  type PostState[M <: Int, Y <: Int, G0 <: Int, G1 <: Int] = (((M * 3) + ((G0 + M) + 1)) + ((G1 * 2) + Y)) + (Y * 1)
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = PostState[Lib[83], Y, 34, (-5)]
  val rtloCheck0 = summon[Rtlo[LibV1, (-5)] =:= 619]
  val rtloCheck1 = summon[Rtlo[LibV1, 0] =:= 629]
  val rtloCheck2 = summon[Rtlo[LibV1, 7] =:= 643]
