package arfatect.mut.oh.M4a_upstream_shell

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0225_OpenHolesRTLO:
  type LibV1[U <: Int] <: Int = (U > 10) match { case true => ((U * (-2)) - 10); case false => ((U * 2) + 12) }
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > 11) match { case true => (((M * 2) + (Y * 1)) + (-4)); case false => (((M * 2) - SafeMod[Y, 3]) + (-5)) }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = Post[Lib[51750], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, (-3)] =:= (-207025)]
  val rtloCheck1 = summon[Rtlo[LibV1, 6] =:= (-207025)]
  val rtloCheck2 = summon[Rtlo[LibV1, 12] =:= (-207025)]
