package arfatect.mut.oh.M0_pure

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0036_OpenHolesRTLO:
  type LibV1[U <: Int] <: Int = (U < 2) match { case true => (U + 4); case false => ((U < 17) match { case true => ((U * 3) - 2); case false => (SafeDiv[U, 2] + 14) }) }
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > 16) match { case true => (((M * (-1)) + (Y * (-2))) + 0); case false => (((M * 1) - SafeMod[Y, 3]) + 6) }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = Post[Lib[75], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, (-8)] =:= (-35)]
  val rtloCheck1 = summon[Rtlo[LibV1, (-5)] =:= (-41)]
  val rtloCheck2 = summon[Rtlo[LibV1, 11] =:= (-73)]
