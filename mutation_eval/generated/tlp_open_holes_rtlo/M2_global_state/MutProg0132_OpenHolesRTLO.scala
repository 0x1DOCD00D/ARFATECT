package arfatect.mut.oh.M2_global_state

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0132_OpenHolesRTLO:
  type LibV1[U <: Int] <: Int = (U < 2) match { case true => (U + 3); case false => ((U < 20) match { case true => ((U * 2) - 6); case false => (SafeDiv[U, 2] + 3) }) }
  type PostState[M <: Int, Y <: Int, G0 <: Int, G1 <: Int] = (((M * 2) + ((G0 + M) + 2)) + ((G1 * 2) + Y)) + (Y * 2)
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = PostState[Lib[110], Y, 64, (-7)]
  val rtloCheck0 = summon[Rtlo[LibV1, 4] =:= 238]
  val rtloCheck1 = summon[Rtlo[LibV1, 6] =:= 244]
  val rtloCheck2 = summon[Rtlo[LibV1, 14] =:= 268]
