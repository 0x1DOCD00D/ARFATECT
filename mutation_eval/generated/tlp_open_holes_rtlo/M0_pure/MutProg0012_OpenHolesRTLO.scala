package arfatect.mut.oh.M0_pure

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0012_OpenHolesRTLO:
  type LibV1[U <: Int] <: Int = (U > 18) match { case true => ((U * (-2)) - 3); case false => ((U * 2) + 6) }
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > 17) match { case true => (((M * (-1)) + (Y * 2)) + (-2)); case false => (((M * 1) - SafeMod[Y, 2]) + (-3)) }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = Post[Lib[(-14)], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, (-1)] =:= (-24)]
  val rtloCheck1 = summon[Rtlo[LibV1, 2] =:= (-25)]
  val rtloCheck2 = summon[Rtlo[LibV1, 14] =:= (-25)]
