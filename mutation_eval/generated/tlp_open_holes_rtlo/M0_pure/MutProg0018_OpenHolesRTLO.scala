package arfatect.mut.oh.M0_pure

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0018_OpenHolesRTLO:
  type LibV1[U <: Int] <: Int = (U < (-3)) match { case true => (U + 10); case false => ((U < 2) match { case true => ((U * 2) - 9); case false => (SafeDiv[U, 4] + 8) }) }
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > 8) match { case true => (((M * 2) + (Y * 2)) + 7); case false => (((M * 2) - SafeMod[Y, 2]) + (-4)) }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = Post[Lib[10], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, 4] =:= 35]
  val rtloCheck1 = summon[Rtlo[LibV1, 7] =:= 41]
  val rtloCheck2 = summon[Rtlo[LibV1, 13] =:= 53]
