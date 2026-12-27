package arfatect.mut.oh.M0_pure

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0039_OpenHolesRTLO:
  type LibV1[U <: Int] <: Int = (U < 1) match { case true => (U + 8); case false => ((U < 17) match { case true => ((U * 2) - 8); case false => (SafeDiv[U, 3] + 5) }) }
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > (-9)) match { case true => (((M * 3) + (Y * 1)) + 3); case false => (((M * 1) - SafeMod[Y, 3]) + (-4)) }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = Post[Lib[324], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, (-6)] =:= 336]
  val rtloCheck1 = summon[Rtlo[LibV1, (-5)] =:= 337]
  val rtloCheck2 = summon[Rtlo[LibV1, 0] =:= 342]
