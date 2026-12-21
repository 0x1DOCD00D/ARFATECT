package arfatect.mut.oh.M0_pure

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0013_OpenHolesRTLO:
  type LibV1[U <: Int] = (SafeDiv[((U + 8) * 5), 2] - 8)
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > (-7)) match { case true => (((M * (-1)) + (Y * (-2))) + 1); case false => (((M * 2) - SafeMod[Y, 3]) + (-2)) }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = Post[Lib[(-6)], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, 7] =:= (-10)]
  val rtloCheck1 = summon[Rtlo[LibV1, 9] =:= (-14)]
  val rtloCheck2 = summon[Rtlo[LibV1, 15] =:= (-26)]
