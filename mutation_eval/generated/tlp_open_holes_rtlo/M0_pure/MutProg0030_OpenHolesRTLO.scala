package arfatect.mut.oh.M0_pure

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0030_OpenHolesRTLO:
  type LibV1[U <: Int] = ((SafeMod[((U * 2) + 5), 11] * 4) + 6)
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > (-1)) match { case true => (((M * 2) + (Y * 2)) + (-5)); case false => (((M * 1) - SafeMod[Y, 2]) + 1) }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = Post[Lib[195], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, (-7)] =:= 73]
  val rtloCheck1 = summon[Rtlo[LibV1, (-4)] =:= 79]
  val rtloCheck2 = summon[Rtlo[LibV1, 2] =:= 91]
