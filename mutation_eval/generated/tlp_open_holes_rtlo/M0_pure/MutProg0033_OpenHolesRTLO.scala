package arfatect.mut.oh.M0_pure

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0033_OpenHolesRTLO:
  type LibV1[U <: Int] = (SafeDiv[((U + 8) * 5), 3] - (-5))
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > (-1)) match { case true => (((M * (-1)) + (Y * 1)) + 9); case false => (((M * 2) - SafeMod[Y, 2]) + 9) }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = Post[Lib[(-86)], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, (-3)] =:= (-240)]
  val rtloCheck1 = summon[Rtlo[LibV1, 5] =:= (-242)]
  val rtloCheck2 = summon[Rtlo[LibV1, 8] =:= (-241)]
