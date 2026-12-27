package arfatect.mut.oh.M4a_upstream_shell

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0215_OpenHolesRTLO:
  type LibV1[U <: Int] = (SafeDiv[((U + 11) * 5), 2] - 3)
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > 11) match { case true => (((M * 2) + (Y * 1)) + 4); case false => (((M * 1) - SafeMod[Y, 3]) + (-3)) }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = Post[Lib[15787], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, (-1)] =:= 78987]
  val rtloCheck1 = summon[Rtlo[LibV1, 3] =:= 78991]
  val rtloCheck2 = summon[Rtlo[LibV1, 14] =:= 79002]
