package arfatect.mut.oh.M0_pure

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0031_OpenHolesRTLO:
  type LibV1[U <: Int] = ((SafeMod[((U * 2) + 10), 7] * 3) + 10)
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > 5) match { case true => (((M * 3) + (Y * (-2))) + (-7)); case false => (((M * 1) - SafeMod[Y, 5]) + (-5)) }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = Post[Lib[301], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, (-6)] =:= 62]
  val rtloCheck1 = summon[Rtlo[LibV1, (-4)] =:= 58]
  val rtloCheck2 = summon[Rtlo[LibV1, 4] =:= 42]
