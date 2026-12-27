package arfatect.mut.oh.M4a_upstream_shell

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0201_OpenHolesRTLO:
  type LibV1[U <: Int] <: Int = (U < (-2)) match { case true => (U + 3); case false => ((U < 9) match { case true => ((U * 2) - 6); case false => (SafeDiv[U, 3] + 5) }) }
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > 13) match { case true => (((M * 2) + (Y * 2)) + (-6)); case false => (((M * 2) - SafeMod[Y, 5]) + 0) }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = Post[Lib[2027], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, (-1)] =:= 1352]
  val rtloCheck1 = summon[Rtlo[LibV1, 2] =:= 1358]
  val rtloCheck2 = summon[Rtlo[LibV1, 12] =:= 1378]
