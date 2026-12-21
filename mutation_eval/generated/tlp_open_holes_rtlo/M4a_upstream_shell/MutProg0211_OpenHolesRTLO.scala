package arfatect.mut.oh.M4a_upstream_shell

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0211_OpenHolesRTLO:
  type LibV1[U <: Int] <: Int = (U < 0) match { case true => (U + 5); case false => ((U < 15) match { case true => ((U * 3) - 9); case false => (SafeDiv[U, 2] + 13) }) }
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > 7) match { case true => (((M * 3) + (Y * 2)) + 5); case false => (((M * 1) - SafeMod[Y, 5]) + (-5)) }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = Post[Lib[1350], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, (-8)] =:= 2053]
  val rtloCheck1 = summon[Rtlo[LibV1, 0] =:= 2069]
  val rtloCheck2 = summon[Rtlo[LibV1, 4] =:= 2077]
