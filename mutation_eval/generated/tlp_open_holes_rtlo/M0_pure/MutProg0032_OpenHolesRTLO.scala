package arfatect.mut.oh.M0_pure

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0032_OpenHolesRTLO:
  type LibV1[U <: Int] <: Int = (U > 2) match { case true => ((U * (-2)) - 5); case false => ((U * 1) + 4) }
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > 4) match { case true => (((M * 3) + (Y * (-2))) + 6); case false => (((M * 2) - SafeMod[Y, 3]) + 6) }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = Post[Lib[103], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, (-8)] =:= (-414)]
  val rtloCheck1 = summon[Rtlo[LibV1, (-4)] =:= (-415)]
  val rtloCheck2 = summon[Rtlo[LibV1, 13] =:= (-417)]
