package arfatect.mut.oh.M4a_upstream_shell

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0234_OpenHolesRTLO:
  type LibV1[U <: Int] = ((SafeMod[((U * 3) + 2), 7] * 4) + (-3))
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > 12) match { case true => (((M * (-1)) + (Y * 1)) + 7); case false => (((M * 1) - SafeMod[Y, 5]) + 5) }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = Post[Lib[322], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, (-7)] =:= 12]
  val rtloCheck1 = summon[Rtlo[LibV1, (-3)] =:= 13]
  val rtloCheck2 = summon[Rtlo[LibV1, 2] =:= 8]
