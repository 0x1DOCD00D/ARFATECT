package arfatect.mut.oh.M0_pure

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0024_OpenHolesRTLO:
  type LibV1[U <: Int] <: Int = (U > 2) match { case true => ((U * 2) - 2); case false => ((U * 3) + 2) }
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > (-9)) match { case true => (((M * 2) + (Y * 1)) + (-7)); case false => (((M * 2) - SafeMod[Y, 5]) + (-1)) }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = Post[Lib[(-121)], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, 5] =:= (-723)]
  val rtloCheck1 = summon[Rtlo[LibV1, 9] =:= (-727)]
  val rtloCheck2 = summon[Rtlo[LibV1, 12] =:= (-725)]
