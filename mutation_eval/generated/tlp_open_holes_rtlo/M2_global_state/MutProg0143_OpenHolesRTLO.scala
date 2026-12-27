package arfatect.mut.oh.M2_global_state

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0143_OpenHolesRTLO:
  type LibV1[U <: Int] <: Int = (U < (-2)) match { case true => (U + 8); case false => ((U < 6) match { case true => ((U * 3) - 6); case false => (SafeDiv[U, 3] + 10) }) }
  type PostState[M <: Int, Y <: Int, G0 <: Int, G1 <: Int] = (((M * 2) + ((G0 + M) + 4)) + ((G1 * 1) + Y)) + (Y * (-1))
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = PostState[Lib[130], Y, 71, (-12)]
  val rtloCheck0 = summon[Rtlo[LibV1, 3] =:= 222]
  val rtloCheck1 = summon[Rtlo[LibV1, 7] =:= 222]
  val rtloCheck2 = summon[Rtlo[LibV1, 9] =:= 222]
