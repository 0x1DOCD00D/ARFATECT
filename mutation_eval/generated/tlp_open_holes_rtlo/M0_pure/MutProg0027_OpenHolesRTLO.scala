package arfatect.mut.oh.M0_pure

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0027_OpenHolesRTLO:
  type LibV1[U <: Int] <: Int = (U < (-1)) match { case true => (U + 10); case false => ((U < 16) match { case true => ((U * 3) - 5); case false => (SafeDiv[U, 4] + 14) }) }
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > 9) match { case true => (((M * 3) + (Y * (-2))) + (-7)); case false => (((M * 2) - SafeMod[Y, 3]) + 1) }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = Post[Lib[144], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, (-4)] =:= 151]
  val rtloCheck1 = summon[Rtlo[LibV1, (-2)] =:= 147]
  val rtloCheck2 = summon[Rtlo[LibV1, 3] =:= 137]
