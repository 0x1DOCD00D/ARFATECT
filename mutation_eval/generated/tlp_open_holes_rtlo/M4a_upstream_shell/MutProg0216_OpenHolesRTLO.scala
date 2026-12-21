package arfatect.mut.oh.M4a_upstream_shell

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0216_OpenHolesRTLO:
  type LibV1[U <: Int] = (SafeDiv[((U + 7) * 3), 2] - 8)
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > 13) match { case true => (((M * 2) + (Y * 1)) + 8); case false => (((M * 1) - SafeMod[Y, 5]) + 11) }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = Post[Lib[15787], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, (-7)] =:= 47367]
  val rtloCheck1 = summon[Rtlo[LibV1, 4] =:= 47378]
  val rtloCheck2 = summon[Rtlo[LibV1, 14] =:= 47388]
