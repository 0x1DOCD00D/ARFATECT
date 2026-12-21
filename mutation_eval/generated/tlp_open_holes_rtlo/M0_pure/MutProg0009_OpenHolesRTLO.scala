package arfatect.mut.oh.M0_pure

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0009_OpenHolesRTLO:
  type LibV1[U <: Int] = (SafeDiv[((U + 3) * 5), 2] - 7)
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > 12) match { case true => (((M * 3) + (Y * 1)) + 8); case false => (((M * 2) - SafeMod[Y, 2]) + 2) }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = Post[Lib[(-13)], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, (-8)] =:= (-62)]
  val rtloCheck1 = summon[Rtlo[LibV1, (-5)] =:= (-61)]
  val rtloCheck2 = summon[Rtlo[LibV1, 15] =:= (-63)]
