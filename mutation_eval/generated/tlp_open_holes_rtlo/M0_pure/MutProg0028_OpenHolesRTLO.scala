package arfatect.mut.oh.M0_pure

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0028_OpenHolesRTLO:
  type LibV1[U <: Int] <: Int = (U > 24) match { case true => ((U * (-2)) - 10); case false => ((U * 3) + 9) }
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > (-6)) match { case true => (((M * (-1)) + (Y * 2)) + 3); case false => (((M * 2) - SafeMod[Y, 2]) + (-3)) }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = Post[Lib[(-49)], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, (-2)] =:= (-279)]
  val rtloCheck1 = summon[Rtlo[LibV1, 4] =:= (-279)]
  val rtloCheck2 = summon[Rtlo[LibV1, 7] =:= (-280)]
