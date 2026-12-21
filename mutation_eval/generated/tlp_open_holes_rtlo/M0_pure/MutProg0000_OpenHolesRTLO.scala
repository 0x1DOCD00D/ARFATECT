package arfatect.mut.oh.M0_pure

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0000_OpenHolesRTLO:
  type LibV1[U <: Int] <: Int = (U < 2) match { case true => (U + 6); case false => ((U < 15) match { case true => ((U * 2) - 6); case false => (SafeDiv[U, 4] + 3) }) }
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > (-3)) match { case true => (((M * 2) + (Y * 2)) + (-5)); case false => (((M * 1) - SafeMod[Y, 2]) + 2) }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = Post[Lib[22], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, (-6)] =:= (-1)]
  val rtloCheck1 = summon[Rtlo[LibV1, (-5)] =:= 1]
  val rtloCheck2 = summon[Rtlo[LibV1, 9] =:= 29]
