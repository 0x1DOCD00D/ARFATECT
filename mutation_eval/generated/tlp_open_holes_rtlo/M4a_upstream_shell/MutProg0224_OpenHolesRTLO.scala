package arfatect.mut.oh.M4a_upstream_shell

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0224_OpenHolesRTLO:
  type LibV1[U <: Int] <: Int = (U < 2) match { case true => (U + 4); case false => ((U < 9) match { case true => ((U * 3) - 7); case false => (SafeDiv[U, 3] + 7) }) }
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > (-7)) match { case true => (((M * (-1)) + (Y * 2)) + (-7)); case false => (((M * 2) - SafeMod[Y, 3]) + (-5)) }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = Post[Lib[165], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, (-6)] =:= (-81)]
  val rtloCheck1 = summon[Rtlo[LibV1, (-2)] =:= (-73)]
  val rtloCheck2 = summon[Rtlo[LibV1, 6] =:= (-57)]
