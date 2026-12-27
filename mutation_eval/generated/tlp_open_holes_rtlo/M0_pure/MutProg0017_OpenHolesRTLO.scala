package arfatect.mut.oh.M0_pure

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0017_OpenHolesRTLO:
  type LibV1[U <: Int] <: Int = (U > (-3)) match { case true => ((U * 3) - 11); case false => ((U * 2) + 2) }
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > 14) match { case true => (((M * (-1)) + (Y * 2)) + (-4)); case false => (((M * 1) - SafeMod[Y, 5]) + 4) }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = Post[Lib[97], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, 8] =:= (-268)]
  val rtloCheck1 = summon[Rtlo[LibV1, 12] =:= (-260)]
  val rtloCheck2 = summon[Rtlo[LibV1, 14] =:= (-256)]
