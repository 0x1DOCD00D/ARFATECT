package arfatect.mut.oh.M4a_upstream_shell

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0200_OpenHolesRTLO:
  type LibV1[U <: Int] <: Int = (U > 24) match { case true => ((U * 3) - 8); case false => ((U * 1) + 10) }
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > 8) match { case true => (((M * (-1)) + (Y * 2)) + 1); case false => (((M * 1) - SafeMod[Y, 2]) + (-2)) }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = Post[Lib[2712], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, (-8)] =:= (-8143)]
  val rtloCheck1 = summon[Rtlo[LibV1, (-7)] =:= (-8141)]
  val rtloCheck2 = summon[Rtlo[LibV1, 15] =:= (-8097)]
