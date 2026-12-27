package arfatect.mut.oh.M0_pure

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0008_OpenHolesRTLO:
  type LibV1[U <: Int] = ((SafeMod[((U * 5) + 8), 5] * 3) + (-1))
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > 3) match { case true => (((M * 2) + (Y * 2)) + 1); case false => (((M * 2) - SafeMod[Y, 3]) + (-3)) }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = Post[Lib[258], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, (-6)] =:= 13]
  val rtloCheck1 = summon[Rtlo[LibV1, (-2)] =:= 13]
  val rtloCheck2 = summon[Rtlo[LibV1, 3] =:= 23]
