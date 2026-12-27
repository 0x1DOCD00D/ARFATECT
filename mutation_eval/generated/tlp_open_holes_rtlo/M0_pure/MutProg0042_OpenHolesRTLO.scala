package arfatect.mut.oh.M0_pure

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0042_OpenHolesRTLO:
  type LibV1[U <: Int] = (SafeDiv[((U + 5) * 4), 2] - (-1))
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > 14) match { case true => (((M * 2) + (Y * (-2))) + 7); case false => (((M * 2) - SafeMod[Y, 3]) + 1) }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = Post[Lib[184], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, (-8)] =:= 781]
  val rtloCheck1 = summon[Rtlo[LibV1, (-6)] =:= 777]
  val rtloCheck2 = summon[Rtlo[LibV1, 2] =:= 761]
