package arfatect.mut.oh.M0_pure

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0034_OpenHolesRTLO:
  type LibV1[U <: Int] = (SafeDiv[((U + 12) * 4), 3] - 4)
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > (-8)) match { case true => (((M * 2) + (Y * (-2))) + 5); case false => (((M * 1) - SafeMod[Y, 2]) + 3) }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = Post[Lib[16], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, (-5)] =:= 81]
  val rtloCheck1 = summon[Rtlo[LibV1, 8] =:= 55]
  val rtloCheck2 = summon[Rtlo[LibV1, 11] =:= 49]
