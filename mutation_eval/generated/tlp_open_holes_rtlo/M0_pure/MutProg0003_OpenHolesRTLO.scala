package arfatect.mut.oh.M0_pure

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0003_OpenHolesRTLO:
  type LibV1[U <: Int] = (SafeDiv[((U + 3) * 5), 2] - 5)
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > 13) match { case true => (((M * 3) + (Y * (-2))) + (-6)); case false => (((M * 2) - SafeMod[Y, 3]) + (-4)) }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = Post[Lib[106], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, (-8)] =:= 811]
  val rtloCheck1 = summon[Rtlo[LibV1, (-4)] =:= 803]
  val rtloCheck2 = summon[Rtlo[LibV1, 3] =:= 789]
