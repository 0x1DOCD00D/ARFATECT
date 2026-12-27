package arfatect.mut.oh.M2_global_state

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0121_OpenHolesRTLO:
  type LibV1[U <: Int] <: Int = (U > 23) match { case true => ((U * 3) - 14); case false => ((U * 1) + 4) }
  type PostState[M <: Int, Y <: Int, G0 <: Int, G1 <: Int] = (((M * 3) + ((G0 + M) + 3)) + ((G1 * 1) + Y)) + (Y * 1)
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = PostState[Lib[131], Y, 53, (-19)]
  val rtloCheck0 = summon[Rtlo[LibV1, (-8)] =:= 1537]
  val rtloCheck1 = summon[Rtlo[LibV1, 4] =:= 1561]
  val rtloCheck2 = summon[Rtlo[LibV1, 12] =:= 1577]
