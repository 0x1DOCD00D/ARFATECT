package arfatect.mut.oh.M4a_upstream_shell

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0240_OpenHolesRTLO:
  type LibV1[U <: Int] <: Int = (U < 5) match { case true => (U + 4); case false => ((U < 13) match { case true => ((U * 3) - 7); case false => (SafeDiv[U, 2] + 8) }) }
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > 12) match { case true => (((M * 3) + (Y * (-2))) + (-4)); case false => (((M * 2) - SafeMod[Y, 5]) + 11) }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = Post[Lib[2160], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, (-7)] =:= 3274]
  val rtloCheck1 = summon[Rtlo[LibV1, 2] =:= 3256]
  val rtloCheck2 = summon[Rtlo[LibV1, 13] =:= 3234]
