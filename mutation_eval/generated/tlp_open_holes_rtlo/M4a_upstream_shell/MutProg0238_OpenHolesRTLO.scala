package arfatect.mut.oh.M4a_upstream_shell

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0238_OpenHolesRTLO:
  type LibV1[U <: Int] = (SafeDiv[((U + 9) * 4), 2] - 2)
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > 0) match { case true => (((M * 2) + (Y * (-2))) + 3); case false => (((M * 2) - SafeMod[Y, 3]) + 9) }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = Post[Lib[15787], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, 6] =:= 63171]
  val rtloCheck1 = summon[Rtlo[LibV1, 7] =:= 63169]
  val rtloCheck2 = summon[Rtlo[LibV1, 8] =:= 63167]
