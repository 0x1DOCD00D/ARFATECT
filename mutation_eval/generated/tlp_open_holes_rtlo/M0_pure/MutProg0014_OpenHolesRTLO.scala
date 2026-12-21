package arfatect.mut.oh.M0_pure

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0014_OpenHolesRTLO:
  type LibV1[U <: Int] = (SafeDiv[((U + 6) * 3), 3] - 5)
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > (-6)) match { case true => (((M * 3) + (Y * (-2))) + 2); case false => (((M * 1) - SafeMod[Y, 3]) + 5) }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = Post[Lib[72], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, (-8)] =:= 237]
  val rtloCheck1 = summon[Rtlo[LibV1, 0] =:= 221]
  val rtloCheck2 = summon[Rtlo[LibV1, 7] =:= 207]
