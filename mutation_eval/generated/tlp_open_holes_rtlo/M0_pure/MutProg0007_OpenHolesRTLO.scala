package arfatect.mut.oh.M0_pure

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0007_OpenHolesRTLO:
  type LibV1[U <: Int] <: Int = (U > 18) match { case true => ((U * 2) - 5); case false => ((U * 2) + 12) }
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > 8) match { case true => (((M * 2) + (Y * (-2))) + (-5)); case false => (((M * 1) - SafeMod[Y, 5]) + 2) }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = Post[Lib[(-58)], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, (-8)] =:= (-99)]
  val rtloCheck1 = summon[Rtlo[LibV1, 2] =:= (-104)]
  val rtloCheck2 = summon[Rtlo[LibV1, 7] =:= (-104)]
