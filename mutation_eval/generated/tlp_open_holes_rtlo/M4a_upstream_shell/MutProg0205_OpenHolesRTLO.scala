package arfatect.mut.oh.M4a_upstream_shell

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0205_OpenHolesRTLO:
  type LibV1[U <: Int] <: Int = (U < 1) match { case true => (U + 2); case false => ((U < 8) match { case true => ((U * 2) - 4); case false => (SafeDiv[U, 4] + 9) }) }
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > 9) match { case true => (((M * (-1)) + (Y * (-2))) + 6); case false => (((M * 1) - SafeMod[Y, 3]) + 7) }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = Post[Lib[734], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, 0] =:= (-186)]
  val rtloCheck1 = summon[Rtlo[LibV1, 9] =:= (-204)]
  val rtloCheck2 = summon[Rtlo[LibV1, 13] =:= (-212)]
