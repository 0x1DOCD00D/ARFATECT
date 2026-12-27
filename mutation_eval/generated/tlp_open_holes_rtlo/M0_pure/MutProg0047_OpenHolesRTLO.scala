package arfatect.mut.oh.M0_pure

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0047_OpenHolesRTLO:
  type LibV1[U <: Int] = (SafeDiv[((U + 6) * 3), 2] - 2)
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > (-4)) match { case true => (((M * (-1)) + (Y * 1)) + (-1)); case false => (((M * 2) - SafeMod[Y, 5]) + 5) }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = Post[Lib[283], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, 0] =:= (-432)]
  val rtloCheck1 = summon[Rtlo[LibV1, 3] =:= (-429)]
  val rtloCheck2 = summon[Rtlo[LibV1, 12] =:= (-420)]
