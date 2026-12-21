package arfatect.mut.oh.M4a_upstream_shell

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0247_OpenHolesRTLO:
  type LibV1[U <: Int] = ((SafeMod[((U * 5) + 3), 11] * 4) + 1)
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > (-3)) match { case true => (((M * 3) + (Y * 2)) + 4); case false => (((M * 2) - SafeMod[Y, 2]) + 9) }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = Post[Lib[27985], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, (-2)] =:= 99]
  val rtloCheck1 = summon[Rtlo[LibV1, 1] =:= 105]
  val rtloCheck2 = summon[Rtlo[LibV1, 15] =:= 133]
