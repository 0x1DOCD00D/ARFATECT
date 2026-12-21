package arfatect.mut.oh.M4a_upstream_shell

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0218_OpenHolesRTLO:
  type LibV1[U <: Int] <: Int = (U < (-3)) match { case true => (U + 3); case false => ((U < 7) match { case true => ((U * 3) - 9); case false => (SafeDiv[U, 2] + 8) }) }
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > (-5)) match { case true => (((M * 3) + (Y * 2)) + (-1)); case false => (((M * 1) - SafeMod[Y, 3]) + 6) }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = Post[Lib[938], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, (-6)] =:= 1418]
  val rtloCheck1 = summon[Rtlo[LibV1, 6] =:= 1442]
  val rtloCheck2 = summon[Rtlo[LibV1, 7] =:= 1444]
