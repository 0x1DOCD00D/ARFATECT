package arfatect.mut.oh.M0_pure

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0015_OpenHolesRTLO:
  type LibV1[U <: Int] = ((SafeMod[((U * 2) + 4), 9] * 3) + (-5))
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > (-2)) match { case true => (((M * 2) + (Y * (-2))) + (-2)); case false => (((M * 1) - SafeMod[Y, 2]) + 1) }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = Post[Lib[85], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, (-7)] =:= 6]
  val rtloCheck1 = summon[Rtlo[LibV1, 8] =:= (-10)]
  val rtloCheck2 = summon[Rtlo[LibV1, 12] =:= (-18)]
