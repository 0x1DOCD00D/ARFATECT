package arfatect.mut.oh.M0_pure

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0019_OpenHolesRTLO:
  type LibV1[U <: Int] = ((SafeMod[((U * 2) + 5), 7] * 4) + (-4))
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > (-5)) match { case true => (((M * 2) + (Y * (-2))) + 7); case false => (((M * 1) - SafeMod[Y, 2]) + (-1)) }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = Post[Lib[241], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, 5] =:= 21]
  val rtloCheck1 = summon[Rtlo[LibV1, 8] =:= 15]
  val rtloCheck2 = summon[Rtlo[LibV1, 10] =:= 11]
