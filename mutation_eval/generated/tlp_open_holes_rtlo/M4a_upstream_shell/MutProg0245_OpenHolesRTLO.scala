package arfatect.mut.oh.M4a_upstream_shell

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0245_OpenHolesRTLO:
  type LibV1[U <: Int] = ((SafeMod[((U * 3) + 3), 9] * 2) + 1)
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > 8) match { case true => (((M * 2) + (Y * 2)) + 5); case false => (((M * 2) - SafeMod[Y, 3]) + 7) }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = Post[Lib[5115], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, 1] =:= 20]
  val rtloCheck1 = summon[Rtlo[LibV1, 2] =:= 23]
  val rtloCheck2 = summon[Rtlo[LibV1, 7] =:= 33]
