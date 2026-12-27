package arfatect.mut.oh.M4a_upstream_shell

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0207_OpenHolesRTLO:
  type LibV1[U <: Int] = ((SafeMod[((U * 3) + 10), 9] * 3) + 0)
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > (-10)) match { case true => (((M * 3) + (Y * 1)) + (-3)); case false => (((M * 1) - SafeMod[Y, 3]) + (-4)) }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = Post[Lib[1297], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, (-1)] =:= 32]
  val rtloCheck1 = summon[Rtlo[LibV1, 0] =:= 33]
  val rtloCheck2 = summon[Rtlo[LibV1, 3] =:= 36]
