package arfatect.mut.oh.M4a_upstream_shell

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0229_OpenHolesRTLO:
  type LibV1[U <: Int] = (SafeDiv[((U + 8) * 4), 3] - 4)
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > 16) match { case true => (((M * 3) + (Y * 2)) + 6); case false => (((M * 2) - SafeMod[Y, 3]) + 9) }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = Post[Lib[12576], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, (-2)] =:= 50324]
  val rtloCheck1 = summon[Rtlo[LibV1, 0] =:= 50328]
  val rtloCheck2 = summon[Rtlo[LibV1, 9] =:= 50346]
