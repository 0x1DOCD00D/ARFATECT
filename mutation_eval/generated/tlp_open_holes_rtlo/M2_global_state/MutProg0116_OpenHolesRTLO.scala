package arfatect.mut.oh.M2_global_state

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0116_OpenHolesRTLO:
  type LibV1[U <: Int] <: Int = (U > 21) match { case true => ((U * (-2)) - 13); case false => ((U * 3) + 2) }
  type PostState[M <: Int, Y <: Int, G0 <: Int, G1 <: Int] = (((M * 2) + ((G0 + M) + 6)) + ((G1 * 1) + Y)) + (Y * 1)
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = PostState[Lib[106], Y, 42, (-30)]
  val rtloCheck0 = summon[Rtlo[LibV1, (-7)] =:= (-671)]
  val rtloCheck1 = summon[Rtlo[LibV1, (-5)] =:= (-667)]
  val rtloCheck2 = summon[Rtlo[LibV1, 15] =:= (-627)]
