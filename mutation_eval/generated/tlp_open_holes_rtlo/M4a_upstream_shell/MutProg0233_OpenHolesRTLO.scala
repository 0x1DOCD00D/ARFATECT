package arfatect.mut.oh.M4a_upstream_shell

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0233_OpenHolesRTLO:
  type LibV1[U <: Int] = ((SafeMod[((U * 3) + 9), 11] * 4) + 2)
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > (-4)) match { case true => (((M * (-1)) + (Y * 2)) + 8); case false => (((M * 2) - SafeMod[Y, 5]) + (-4)) }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = Post[Lib[1865], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, (-5)] =:= (-24)]
  val rtloCheck1 = summon[Rtlo[LibV1, 6] =:= (-2)]
  val rtloCheck2 = summon[Rtlo[LibV1, 7] =:= 0]
