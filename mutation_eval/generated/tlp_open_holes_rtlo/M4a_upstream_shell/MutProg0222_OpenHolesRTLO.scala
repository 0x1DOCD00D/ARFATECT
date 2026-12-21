package arfatect.mut.oh.M4a_upstream_shell

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0222_OpenHolesRTLO:
  type LibV1[U <: Int] <: Int = (U < (-1)) match { case true => (U + 3); case false => ((U < 15) match { case true => ((U * 3) - 1); case false => (SafeDiv[U, 2] + 7) }) }
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > (-10)) match { case true => (((M * 3) + (Y * 2)) + 4); case false => (((M * 2) - SafeMod[Y, 3]) + 6) }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = Post[Lib[711], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, (-5)] =:= 1080]
  val rtloCheck1 = summon[Rtlo[LibV1, 1] =:= 1092]
  val rtloCheck2 = summon[Rtlo[LibV1, 8] =:= 1106]
