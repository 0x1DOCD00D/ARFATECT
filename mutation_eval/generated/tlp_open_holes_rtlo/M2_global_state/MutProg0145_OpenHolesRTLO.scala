package arfatect.mut.oh.M2_global_state

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0145_OpenHolesRTLO:
  type LibV1[U <: Int] <: Int = (U > 4) match { case true => ((U * (-2)) - 4); case false => ((U * 3) + 2) }
  type PostState[M <: Int, Y <: Int, G0 <: Int, G1 <: Int] = (((M * 2) + ((G0 + M) + 2)) + ((G1 * 1) + Y)) + (Y * (-1))
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = PostState[Lib[(-1929)], Y, 53, 2052]
  val rtloCheck0 = summon[Rtlo[LibV1, (-1)] =:= (-15248)]
  val rtloCheck1 = summon[Rtlo[LibV1, 1] =:= (-15248)]
  val rtloCheck2 = summon[Rtlo[LibV1, 9] =:= (-15248)]
