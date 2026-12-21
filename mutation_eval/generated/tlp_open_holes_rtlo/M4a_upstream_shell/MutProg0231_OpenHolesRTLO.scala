package arfatect.mut.oh.M4a_upstream_shell

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0231_OpenHolesRTLO:
  type LibV1[U <: Int] <: Int = (U < (-2)) match { case true => (U + 6); case false => ((U < 10) match { case true => ((U * 3) - 7); case false => (SafeDiv[U, 4] + 13) }) }
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > (-2)) match { case true => (((M * 3) + (Y * 1)) + 6); case false => (((M * 1) - SafeMod[Y, 5]) + 4) }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = Post[Lib[1740], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, 1] =:= 1351]
  val rtloCheck1 = summon[Rtlo[LibV1, 6] =:= 1356]
  val rtloCheck2 = summon[Rtlo[LibV1, 15] =:= 1365]
