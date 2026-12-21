package arfatect.mut.oh.M0_pure

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0020_OpenHolesRTLO:
  type LibV1[U <: Int] <: Int = (U < (-3)) match { case true => (U + 2); case false => ((U < 2) match { case true => ((U * 2) - 4); case false => (SafeDiv[U, 2] + 4) }) }
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > (-8)) match { case true => (((M * (-1)) + (Y * (-2))) + 7); case false => (((M * 1) - SafeMod[Y, 3]) + (-2)) }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = Post[Lib[159], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, (-6)] =:= (-64)]
  val rtloCheck1 = summon[Rtlo[LibV1, 7] =:= (-90)]
  val rtloCheck2 = summon[Rtlo[LibV1, 9] =:= (-94)]
