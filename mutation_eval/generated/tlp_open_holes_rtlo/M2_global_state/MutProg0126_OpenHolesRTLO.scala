package arfatect.mut.oh.M2_global_state

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0126_OpenHolesRTLO:
  type LibV1[U <: Int] = ((SafeMod[((U * 5) + 1), 7] * 2) + 4)
  type PostState[M <: Int, Y <: Int, G0 <: Int, G1 <: Int] = (((M * 2) + ((G0 + M) + 6)) + ((G1 * 1) + Y)) + (Y * 1)
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = PostState[Lib[(-5063)], Y, 26, 5122]
  val rtloCheck0 = summon[Rtlo[LibV1, 3] =:= 5160]
  val rtloCheck1 = summon[Rtlo[LibV1, 6] =:= 5166]
  val rtloCheck2 = summon[Rtlo[LibV1, 9] =:= 5172]
