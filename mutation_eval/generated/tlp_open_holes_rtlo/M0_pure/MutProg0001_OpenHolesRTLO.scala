package arfatect.mut.oh.M0_pure

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0001_OpenHolesRTLO:
  type LibV1[U <: Int] <: Int = (U < 3) match { case true => (U + 5); case false => ((U < 9) match { case true => ((U * 2) - 3); case false => (SafeDiv[U, 3] + 3) }) }
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > 13) match { case true => (((M * 2) + (Y * 2)) + (-4)); case false => (((M * 1) - SafeMod[Y, 3]) + (-2)) }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = Post[Lib[20], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, (-8)] =:= 9]
  val rtloCheck1 = summon[Rtlo[LibV1, (-7)] =:= 8]
  val rtloCheck2 = summon[Rtlo[LibV1, (-4)] =:= 8]
