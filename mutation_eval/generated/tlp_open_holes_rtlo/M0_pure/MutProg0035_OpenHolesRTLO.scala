package arfatect.mut.oh.M0_pure

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0035_OpenHolesRTLO:
  type LibV1[U <: Int] <: Int = (U > 25) match { case true => ((U * (-2)) - 4); case false => ((U * 1) + 10) }
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > 4) match { case true => (((M * (-1)) + (Y * (-2))) + 5); case false => (((M * 2) - SafeMod[Y, 5]) + (-5)) }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = Post[Lib[120], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, (-7)] =:= (-491)]
  val rtloCheck1 = summon[Rtlo[LibV1, (-2)] =:= (-491)]
  val rtloCheck2 = summon[Rtlo[LibV1, 0] =:= (-493)]
