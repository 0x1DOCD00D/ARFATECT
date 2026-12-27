package arfatect.mut.oh.M0_pure

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0041_OpenHolesRTLO:
  type LibV1[U <: Int] = ((SafeMod[((U * 5) + 6), 9] * 2) + 5)
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > (-2)) match { case true => (((M * (-1)) + (Y * 2)) + 3); case false => (((M * 1) - SafeMod[Y, 2]) + (-5)) }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = Post[Lib[126], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, (-8)] =:= (-30)]
  val rtloCheck1 = summon[Rtlo[LibV1, 2] =:= (-10)]
  val rtloCheck2 = summon[Rtlo[LibV1, 12] =:= 10]
