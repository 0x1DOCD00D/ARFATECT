package arfatect.mut.oh.M0_pure

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0043_OpenHolesRTLO:
  type LibV1[U <: Int] <: Int = (U > 5) match { case true => ((U * (-2)) - 8); case false => ((U * 2) + 9) }
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > 8) match { case true => (((M * 2) + (Y * (-2))) + 4); case false => (((M * 2) - SafeMod[Y, 5]) + 4) }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = Post[Lib[280], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, (-8)] =:= (-1129)]
  val rtloCheck1 = summon[Rtlo[LibV1, 4] =:= (-1136)]
  val rtloCheck2 = summon[Rtlo[LibV1, 12] =:= (-1134)]
