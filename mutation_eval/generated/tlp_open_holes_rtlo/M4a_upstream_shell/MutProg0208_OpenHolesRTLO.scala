package arfatect.mut.oh.M4a_upstream_shell

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0208_OpenHolesRTLO:
  type LibV1[U <: Int] <: Int = (U < (-4)) match { case true => (U + 4); case false => ((U < 14) match { case true => ((U * 2) - 4); case false => (SafeDiv[U, 4] + 3) }) }
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > (-3)) match { case true => (((M * (-1)) + (Y * 1)) + 3); case false => (((M * 2) - SafeMod[Y, 2]) + (-4)) }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = Post[Lib[558], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, 4] =:= (-135)]
  val rtloCheck1 = summon[Rtlo[LibV1, 11] =:= (-128)]
  val rtloCheck2 = summon[Rtlo[LibV1, 12] =:= (-127)]
