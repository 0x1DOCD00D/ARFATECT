package arfatect.mut.oh.M4a_upstream_shell

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0239_OpenHolesRTLO:
  type LibV1[U <: Int] <: Int = (U < 0) match { case true => (U + 2); case false => ((U < 13) match { case true => ((U * 3) - 1); case false => (SafeDiv[U, 4] + 7) }) }
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > 11) match { case true => (((M * 2) + (Y * 2)) + 1); case false => (((M * 2) - SafeMod[Y, 2]) + 5) }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = Post[Lib[3491], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, (-1)] =:= 1757]
  val rtloCheck1 = summon[Rtlo[LibV1, 5] =:= 1769]
  val rtloCheck2 = summon[Rtlo[LibV1, 15] =:= 1789]
