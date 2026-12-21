package arfatect.mut.oh.M4a_upstream_shell

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0227_OpenHolesRTLO:
  type LibV1[U <: Int] <: Int = (U > 25) match { case true => ((U * 2) - 12); case false => ((U * 3) + 6) }
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > (-8)) match { case true => (((M * (-1)) + (Y * 1)) + (-3)); case false => (((M * 2) - SafeMod[Y, 5]) + 6) }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = Post[Lib[30074], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, (-7)] =:= (-60146)]
  val rtloCheck1 = summon[Rtlo[LibV1, 5] =:= (-60134)]
  val rtloCheck2 = summon[Rtlo[LibV1, 11] =:= (-60128)]
