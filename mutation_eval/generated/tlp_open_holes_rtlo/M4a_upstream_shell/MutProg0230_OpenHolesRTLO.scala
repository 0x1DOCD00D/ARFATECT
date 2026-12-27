package arfatect.mut.oh.M4a_upstream_shell

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0230_OpenHolesRTLO:
  type LibV1[U <: Int] <: Int = (U > 17) match { case true => ((U * 2) - 7); case false => ((U * 3) + 2) }
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > 20) match { case true => (((M * 3) + (Y * 2)) + 7); case false => (((M * 2) - SafeMod[Y, 2]) + 7) }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = Post[Lib[1801], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, (-5)] =:= 10782]
  val rtloCheck1 = summon[Rtlo[LibV1, 11] =:= 10814]
  val rtloCheck2 = summon[Rtlo[LibV1, 13] =:= 10818]
