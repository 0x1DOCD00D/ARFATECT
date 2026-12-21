package arfatect.mut.oh.M4a_upstream_shell

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0204_OpenHolesRTLO:
  type LibV1[U <: Int] = (SafeDiv[((U + 14) * 3), 3] - 1)
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > 5) match { case true => (((M * (-1)) + (Y * 2)) + 6); case false => (((M * 1) - SafeMod[Y, 2]) + 1) }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = Post[Lib[971], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, (-4)] =:= (-986)]
  val rtloCheck1 = summon[Rtlo[LibV1, 6] =:= (-966)]
  val rtloCheck2 = summon[Rtlo[LibV1, 15] =:= (-948)]
