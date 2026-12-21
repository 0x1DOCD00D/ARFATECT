package arfatect.mut.oh.M4a_upstream_shell

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0213_OpenHolesRTLO:
  type LibV1[U <: Int] = (SafeDiv[((U + 10) * 3), 2] - (-3))
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > 8) match { case true => (((M * (-1)) + (Y * 1)) + 5); case false => (((M * 1) - SafeMod[Y, 3]) + (-2)) }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = Post[Lib[7516], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, 3] =:= (-11284)]
  val rtloCheck1 = summon[Rtlo[LibV1, 8] =:= (-11279)]
  val rtloCheck2 = summon[Rtlo[LibV1, 11] =:= (-11276)]
