package arfatect.mut.oh.M4a_upstream_shell

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0206_OpenHolesRTLO:
  type LibV1[U <: Int] <: Int = (U < (-2)) match { case true => (U + 6); case false => ((U < 14) match { case true => ((U * 2) - 8); case false => (SafeDiv[U, 2] + 4) }) }
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > (-7)) match { case true => (((M * 3) + (Y * (-2))) + (-2)); case false => (((M * 2) - SafeMod[Y, 2]) + (-1)) }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = Post[Lib[1699], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, (-5)] =:= 2567]
  val rtloCheck1 = summon[Rtlo[LibV1, (-3)] =:= 2563]
  val rtloCheck2 = summon[Rtlo[LibV1, 3] =:= 2551]
