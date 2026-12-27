package arfatect.mut.oh.M0_pure

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0037_OpenHolesRTLO:
  type LibV1[U <: Int] <: Int = (U < 5) match { case true => (U + 10); case false => ((U < 12) match { case true => ((U * 3) - 9); case false => (SafeDiv[U, 4] + 5) }) }
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > 16) match { case true => (((M * (-1)) + (Y * (-2))) + (-3)); case false => (((M * 1) - SafeMod[Y, 3]) + (-4)) }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = Post[Lib[106], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, (-6)] =:= (-22)]
  val rtloCheck1 = summon[Rtlo[LibV1, 7] =:= (-48)]
  val rtloCheck2 = summon[Rtlo[LibV1, 12] =:= (-58)]
