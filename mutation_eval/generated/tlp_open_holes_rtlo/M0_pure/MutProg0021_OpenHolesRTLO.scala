package arfatect.mut.oh.M0_pure

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0021_OpenHolesRTLO:
  type LibV1[U <: Int] = ((SafeMod[((U * 5) + 3), 11] * 2) + 8)
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > (-9)) match { case true => (((M * 2) + (Y * 2)) + (-5)); case false => (((M * 1) - SafeMod[Y, 2]) + 4) }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = Post[Lib[210], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, (-7)] =:= 29]
  val rtloCheck1 = summon[Rtlo[LibV1, (-4)] =:= 35]
  val rtloCheck2 = summon[Rtlo[LibV1, 7] =:= 57]
