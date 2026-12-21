package arfatect.mut.oh.M0_pure

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0029_OpenHolesRTLO:
  type LibV1[U <: Int] <: Int = (U < 5) match { case true => (U + 6); case false => ((U < 10) match { case true => ((U * 3) - 9); case false => (SafeDiv[U, 2] + 3) }) }
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > (-3)) match { case true => (((M * 3) + (Y * 2)) + (-4)); case false => (((M * 1) - SafeMod[Y, 2]) + 4) }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = Post[Lib[12], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, (-6)] =:= 11]
  val rtloCheck1 = summon[Rtlo[LibV1, (-5)] =:= 13]
  val rtloCheck2 = summon[Rtlo[LibV1, 5] =:= 33]
