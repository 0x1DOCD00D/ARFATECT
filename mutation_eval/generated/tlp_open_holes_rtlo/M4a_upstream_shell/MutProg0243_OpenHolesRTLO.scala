package arfatect.mut.oh.M4a_upstream_shell

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0243_OpenHolesRTLO:
  type LibV1[U <: Int] = (SafeDiv[((U + 8) * 4), 3] - (-3))
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > 20) match { case true => (((M * (-1)) + (Y * (-2))) + (-3)); case false => (((M * 2) - SafeMod[Y, 3]) + 5) }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = Post[Lib[3261], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, (-7)] =:= (-4350)]
  val rtloCheck1 = summon[Rtlo[LibV1, 11] =:= (-4386)]
  val rtloCheck2 = summon[Rtlo[LibV1, 13] =:= (-4390)]
