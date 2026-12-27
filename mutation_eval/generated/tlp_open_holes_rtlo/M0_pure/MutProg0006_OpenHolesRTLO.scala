package arfatect.mut.oh.M0_pure

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0006_OpenHolesRTLO:
  type LibV1[U <: Int] = ((SafeMod[((U * 2) + 9), 9] * 4) + (-5))
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > 19) match { case true => (((M * 2) + (Y * 1)) + (-1)); case false => (((M * 1) - SafeMod[Y, 2]) + 5) }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = Post[Lib[(-8)], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, (-6)] =:= (-28)]
  val rtloCheck1 = summon[Rtlo[LibV1, (-4)] =:= (-28)]
  val rtloCheck2 = summon[Rtlo[LibV1, 5] =:= (-29)]
