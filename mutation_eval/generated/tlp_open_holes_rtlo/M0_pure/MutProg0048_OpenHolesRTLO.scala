package arfatect.mut.oh.M0_pure

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0048_OpenHolesRTLO:
  type LibV1[U <: Int] <: Int = (U < (-4)) match { case true => (U + 9); case false => ((U < 7) match { case true => ((U * 3) - 5); case false => (SafeDiv[U, 2] + 8) }) }
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > 11) match { case true => (((M * 3) + (Y * 1)) + 3); case false => (((M * 1) - SafeMod[Y, 2]) + (-2)) }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = Post[Lib[85], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, (-6)] =:= 147]
  val rtloCheck1 = summon[Rtlo[LibV1, (-2)] =:= 151]
  val rtloCheck2 = summon[Rtlo[LibV1, 2] =:= 155]
