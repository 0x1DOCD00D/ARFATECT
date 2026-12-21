package arfatect.mut.oh.M0_pure

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0011_OpenHolesRTLO:
  type LibV1[U <: Int] = (SafeDiv[((U + 4) * 4), 2] - 5)
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > 2) match { case true => (((M * 2) + (Y * 2)) + 4); case false => (((M * 2) - SafeMod[Y, 3]) + 9) }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = Post[Lib[254], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, 6] =:= 1038]
  val rtloCheck1 = summon[Rtlo[LibV1, 8] =:= 1042]
  val rtloCheck2 = summon[Rtlo[LibV1, 12] =:= 1050]
