package arfatect.mut.oh.M2_global_state

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0134_OpenHolesRTLO:
  type LibV1[U <: Int] <: Int = (U > 11) match { case true => ((U * 3) - 14); case false => ((U * 3) + 10) }
  type PostState[M <: Int, Y <: Int, G0 <: Int, G1 <: Int] = (((M * 3) + ((G0 + M) + 3)) + ((G1 * 1) + Y)) + (Y * 1)
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = PostState[Lib[127], Y, 54, (-24)]
  val rtloCheck0 = summon[Rtlo[LibV1, (-8)] =:= 1485]
  val rtloCheck1 = summon[Rtlo[LibV1, (-6)] =:= 1489]
  val rtloCheck2 = summon[Rtlo[LibV1, 12] =:= 1525]
