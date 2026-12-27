package arfatect.mut.oh.M0_pure

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0044_OpenHolesRTLO:
  type LibV1[U <: Int] = ((SafeMod[((U * 2) + 11), 7] * 4) + 5)
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > (-4)) match { case true => (((M * (-1)) + (Y * (-2))) + 0); case false => (((M * 1) - SafeMod[Y, 5]) + 3) }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = Post[Lib[25], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, (-1)] =:= (-23)]
  val rtloCheck1 = summon[Rtlo[LibV1, 6] =:= (-37)]
  val rtloCheck2 = summon[Rtlo[LibV1, 13] =:= (-51)]
