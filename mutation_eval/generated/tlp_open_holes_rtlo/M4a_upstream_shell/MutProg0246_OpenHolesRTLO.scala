package arfatect.mut.oh.M4a_upstream_shell

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0246_OpenHolesRTLO:
  type LibV1[U <: Int] = ((SafeMod[((U * 2) + 8), 5] * 3) + 2)
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > 16) match { case true => (((M * 2) + (Y * (-2))) + 1); case false => (((M * 2) - SafeMod[Y, 5]) + 9) }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = Post[Lib[1297], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, (-4)] =:= 29]
  val rtloCheck1 = summon[Rtlo[LibV1, (-1)] =:= 26]
  val rtloCheck2 = summon[Rtlo[LibV1, 4] =:= 21]
