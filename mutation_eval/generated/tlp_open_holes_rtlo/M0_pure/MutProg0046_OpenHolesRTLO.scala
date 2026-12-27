package arfatect.mut.oh.M0_pure

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0046_OpenHolesRTLO:
  type LibV1[U <: Int] = ((SafeMod[((U * 5) + 5), 5] * 3) + 6)
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > (-1)) match { case true => (((M * 2) + (Y * 1)) + 6); case false => (((M * 1) - SafeMod[Y, 2]) + 4) }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = Post[Lib[(-118)], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, (-8)] =:= 10]
  val rtloCheck1 = summon[Rtlo[LibV1, 0] =:= 18]
  val rtloCheck2 = summon[Rtlo[LibV1, 5] =:= 23]
