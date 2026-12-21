package arfatect.mut.oh.M0_pure

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0004_OpenHolesRTLO:
  type LibV1[U <: Int] <: Int = (U > 24) match { case true => ((U * 2) - 8); case false => ((U * 3) + 3) }
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > (-9)) match { case true => (((M * (-1)) + (Y * 1)) + (-1)); case false => (((M * 2) - SafeMod[Y, 3]) + 5) }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = Post[Lib[17], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, 6] =:= (-49)]
  val rtloCheck1 = summon[Rtlo[LibV1, 7] =:= (-48)]
  val rtloCheck2 = summon[Rtlo[LibV1, 9] =:= (-46)]
