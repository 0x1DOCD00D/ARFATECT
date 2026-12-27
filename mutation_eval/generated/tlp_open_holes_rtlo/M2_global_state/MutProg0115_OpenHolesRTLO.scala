package arfatect.mut.oh.M2_global_state

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0115_OpenHolesRTLO:
  type LibV1[U <: Int] <: Int = (U > 18) match { case true => ((U * 2) - 5); case false => ((U * 1) + 9) }
  type PostState[M <: Int, Y <: Int, G0 <: Int, G1 <: Int] = (((M * 2) + ((G0 + M) + 4)) + ((G1 * 2) + Y)) + (Y * 2)
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = PostState[Lib[115], Y, 57, 8]
  val rtloCheck0 = summon[Rtlo[LibV1, (-6)] =:= 734]
  val rtloCheck1 = summon[Rtlo[LibV1, 12] =:= 788]
  val rtloCheck2 = summon[Rtlo[LibV1, 13] =:= 791]
