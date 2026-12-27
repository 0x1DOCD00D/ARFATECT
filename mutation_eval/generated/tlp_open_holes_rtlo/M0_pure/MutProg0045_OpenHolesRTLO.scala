package arfatect.mut.oh.M0_pure

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0045_OpenHolesRTLO:
  type LibV1[U <: Int] = (SafeDiv[((U + 7) * 5), 3] - 7)
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > (-8)) match { case true => (((M * 2) + (Y * (-2))) + (-4)); case false => (((M * 1) - SafeMod[Y, 2]) + (-2)) }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = Post[Lib[122], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, 7] =:= 398]
  val rtloCheck1 = summon[Rtlo[LibV1, 12] =:= 388]
  val rtloCheck2 = summon[Rtlo[LibV1, 14] =:= 384]
