package arfatect.mut.oh.M4a_upstream_shell

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0241_OpenHolesRTLO:
  type LibV1[U <: Int] <: Int = (U < 2) match { case true => (U + 3); case false => ((U < 16) match { case true => ((U * 3) - 5); case false => (SafeDiv[U, 4] + 11) }) }
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > (-6)) match { case true => (((M * 2) + (Y * (-2))) + 4); case false => (((M * 2) - SafeMod[Y, 5]) + 8) }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = Post[Lib[7], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, 0] =:= 36]
  val rtloCheck1 = summon[Rtlo[LibV1, 2] =:= 32]
  val rtloCheck2 = summon[Rtlo[LibV1, 4] =:= 28]
