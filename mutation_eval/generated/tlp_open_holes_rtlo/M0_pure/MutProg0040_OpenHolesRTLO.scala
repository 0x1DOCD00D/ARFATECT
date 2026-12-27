package arfatect.mut.oh.M0_pure

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0040_OpenHolesRTLO:
  type LibV1[U <: Int] <: Int = (U > 11) match { case true => ((U * (-2)) - 10); case false => ((U * 3) + 1) }
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > 8) match { case true => (((M * 2) + (Y * (-2))) + 6); case false => (((M * 1) - SafeMod[Y, 3]) + (-3)) }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = Post[Lib[70], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, (-4)] =:= (-152)]
  val rtloCheck1 = summon[Rtlo[LibV1, 5] =:= (-155)]
  val rtloCheck2 = summon[Rtlo[LibV1, 9] =:= (-153)]
