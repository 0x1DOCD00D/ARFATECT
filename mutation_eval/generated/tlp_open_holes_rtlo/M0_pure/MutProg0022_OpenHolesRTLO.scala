package arfatect.mut.oh.M0_pure

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0022_OpenHolesRTLO:
  type LibV1[U <: Int] <: Int = (U < (-2)) match { case true => (U + 8); case false => ((U < 3) match { case true => ((U * 2) - 2); case false => (SafeDiv[U, 4] + 9) }) }
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > 15) match { case true => (((M * (-1)) + (Y * (-2))) + (-7)); case false => (((M * 2) - SafeMod[Y, 5]) + (-3)) }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = Post[Lib[196], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, (-6)] =:= (-53)]
  val rtloCheck1 = summon[Rtlo[LibV1, (-3)] =:= (-59)]
  val rtloCheck2 = summon[Rtlo[LibV1, (-1)] =:= (-63)]
