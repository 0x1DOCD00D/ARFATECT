package arfatect.mut.oh.M0_pure

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0026_OpenHolesRTLO:
  type LibV1[U <: Int] <: Int = (U > (-4)) match { case true => ((U * 2) - 7); case false => ((U * 1) + 9) }
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > 19) match { case true => (((M * (-1)) + (Y * (-2))) + 4); case false => (((M * 2) - SafeMod[Y, 5]) + 3) }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = Post[Lib[(-36)], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, 3] =:= (-54)]
  val rtloCheck1 = summon[Rtlo[LibV1, 5] =:= (-51)]
  val rtloCheck2 = summon[Rtlo[LibV1, 11] =:= (-52)]
