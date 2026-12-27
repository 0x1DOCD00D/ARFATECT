package arfatect.mut.oh.M0_pure

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0038_OpenHolesRTLO:
  type LibV1[U <: Int] = (SafeDiv[((U + 3) * 3), 3] - 4)
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > 16) match { case true => (((M * 2) + (Y * 1)) + 8); case false => (((M * 2) - SafeMod[Y, 5]) + 2) }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = Post[Lib[(-17)], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, 0] =:= (-34)]
  val rtloCheck1 = summon[Rtlo[LibV1, 4] =:= (-38)]
  val rtloCheck2 = summon[Rtlo[LibV1, 6] =:= (-35)]
