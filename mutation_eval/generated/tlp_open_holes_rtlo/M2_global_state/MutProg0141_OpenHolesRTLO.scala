package arfatect.mut.oh.M2_global_state

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0141_OpenHolesRTLO:
  type LibV1[U <: Int] <: Int = (U > 2) match { case true => ((U * 2) - 2); case false => ((U * 1) + 4) }
  type PostState[M <: Int, Y <: Int, G0 <: Int, G1 <: Int] = (((M * 2) + ((G0 + M) + 2)) + ((G1 * 1) + Y)) + (Y * 1)
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = PostState[Lib[22], Y, 16, 6]
  val rtloCheck0 = summon[Rtlo[LibV1, 2] =:= 154]
  val rtloCheck1 = summon[Rtlo[LibV1, 8] =:= 166]
  val rtloCheck2 = summon[Rtlo[LibV1, 9] =:= 168]
