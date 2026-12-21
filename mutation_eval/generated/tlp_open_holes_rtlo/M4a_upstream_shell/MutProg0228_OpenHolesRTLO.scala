package arfatect.mut.oh.M4a_upstream_shell

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0228_OpenHolesRTLO:
  type LibV1[U <: Int] = (SafeDiv[((U + 8) * 4), 2] - (-5))
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > 19) match { case true => (((M * 3) + (Y * (-2))) + 9); case false => (((M * 2) - SafeMod[Y, 2]) + 4) }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = Post[Lib[3775], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, (-6)] =:= 22734]
  val rtloCheck1 = summon[Rtlo[LibV1, (-4)] =:= 22730]
  val rtloCheck2 = summon[Rtlo[LibV1, 6] =:= 22710]
