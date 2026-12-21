package arfatect.mut.oh.M0_pure

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0023_OpenHolesRTLO:
  type LibV1[U <: Int] = (SafeDiv[((U + 14) * 3), 2] - 9)
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > 10) match { case true => (((M * 2) + (Y * 2)) + 1); case false => (((M * 2) - SafeMod[Y, 2]) + 3) }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = Post[Lib[96], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, 3] =:= 319]
  val rtloCheck1 = summon[Rtlo[LibV1, 8] =:= 329]
  val rtloCheck2 = summon[Rtlo[LibV1, 12] =:= 337]
