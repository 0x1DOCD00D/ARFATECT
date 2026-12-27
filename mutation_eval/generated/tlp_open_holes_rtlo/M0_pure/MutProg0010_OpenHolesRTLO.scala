package arfatect.mut.oh.M0_pure

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0010_OpenHolesRTLO:
  type LibV1[U <: Int] <: Int = (U < (-3)) match { case true => (U + 7); case false => ((U < 7) match { case true => ((U * 3) - 3); case false => (SafeDiv[U, 4] + 8) }) }
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > 8) match { case true => (((M * 2) + (Y * (-2))) + 9); case false => (((M * 2) - SafeMod[Y, 2]) + 8) }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = Post[Lib[270], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, (-4)] =:= 167]
  val rtloCheck1 = summon[Rtlo[LibV1, 7] =:= 145]
  val rtloCheck2 = summon[Rtlo[LibV1, 12] =:= 135]
