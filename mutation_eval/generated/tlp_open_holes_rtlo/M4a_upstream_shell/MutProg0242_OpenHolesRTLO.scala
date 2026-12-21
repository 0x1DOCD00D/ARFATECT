package arfatect.mut.oh.M4a_upstream_shell

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0242_OpenHolesRTLO:
  type LibV1[U <: Int] = ((SafeMod[((U * 2) + 8), 9] * 4) + 9)
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > 1) match { case true => (((M * (-1)) + (Y * 1)) + 9); case false => (((M * 1) - SafeMod[Y, 3]) + 0) }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = Post[Lib[9576], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, 0] =:= (-32)]
  val rtloCheck1 = summon[Rtlo[LibV1, 4] =:= (-28)]
  val rtloCheck2 = summon[Rtlo[LibV1, 13] =:= (-19)]
