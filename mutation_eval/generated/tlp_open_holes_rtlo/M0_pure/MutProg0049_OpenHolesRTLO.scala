package arfatect.mut.oh.M0_pure

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0049_OpenHolesRTLO:
  type LibV1[U <: Int] = ((SafeMod[((U * 3) + 10), 9] * 4) + (-5))
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > (-2)) match { case true => (((M * (-1)) + (Y * 1)) + 2); case false => (((M * 2) - SafeMod[Y, 2]) + 8) }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = Post[Lib[(-70)], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, (-6)] =:= (-18)]
  val rtloCheck1 = summon[Rtlo[LibV1, 10] =:= (-18)]
  val rtloCheck2 = summon[Rtlo[LibV1, 14] =:= 29]
