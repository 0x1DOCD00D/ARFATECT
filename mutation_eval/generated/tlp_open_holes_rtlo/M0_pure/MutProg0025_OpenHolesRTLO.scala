package arfatect.mut.oh.M0_pure

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0025_OpenHolesRTLO:
  type LibV1[U <: Int] <: Int = (U < 6) match { case true => (U + 10); case false => ((U < 19) match { case true => ((U * 3) - 1); case false => (SafeDiv[U, 3] + 5) }) }
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > 0) match { case true => (((M * 3) + (Y * 2)) + 8); case false => (((M * 1) - SafeMod[Y, 3]) + (-4)) }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = Post[Lib[44], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, (-7)] =:= 51]
  val rtloCheck1 = summon[Rtlo[LibV1, 6] =:= 77]
  val rtloCheck2 = summon[Rtlo[LibV1, 13] =:= 91]
