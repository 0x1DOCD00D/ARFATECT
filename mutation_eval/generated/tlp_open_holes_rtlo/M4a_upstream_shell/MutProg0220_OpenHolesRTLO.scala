package arfatect.mut.oh.M4a_upstream_shell

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0220_OpenHolesRTLO:
  type LibV1[U <: Int] = ((SafeMod[((U * 5) + 5), 7] * 3) + 10)
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > 3) match { case true => (((M * (-1)) + (Y * (-2))) + (-3)); case false => (((M * 1) - SafeMod[Y, 5]) + (-4)) }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = Post[Lib[165], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, 5] =:= (-35)]
  val rtloCheck1 = summon[Rtlo[LibV1, 11] =:= (-47)]
  val rtloCheck2 = summon[Rtlo[LibV1, 15] =:= (-55)]
