package arfatect.mut.oh.M4a_upstream_shell

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0212_OpenHolesRTLO:
  type LibV1[U <: Int] = (SafeDiv[((U + 5) * 4), 2] - 8)
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > (-10)) match { case true => (((M * 2) + (Y * (-2))) + 6); case false => (((M * 2) - SafeMod[Y, 5]) + 9) }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = Post[Lib[715], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, (-7)] =:= 2884]
  val rtloCheck1 = summon[Rtlo[LibV1, 6] =:= 2858]
  val rtloCheck2 = summon[Rtlo[LibV1, 15] =:= 2840]
