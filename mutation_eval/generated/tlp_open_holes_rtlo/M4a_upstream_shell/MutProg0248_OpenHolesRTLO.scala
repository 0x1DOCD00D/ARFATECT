package arfatect.mut.oh.M4a_upstream_shell

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0248_OpenHolesRTLO:
  type LibV1[U <: Int] <: Int = (U > 2) match { case true => ((U * 3) - 1); case false => ((U * 1) + 6) }
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > 17) match { case true => (((M * 2) + (Y * 2)) + (-6)); case false => (((M * 1) - SafeMod[Y, 5]) + (-3)) }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = Post[Lib[4060], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, (-8)] =:= 24336]
  val rtloCheck1 = summon[Rtlo[LibV1, (-6)] =:= 24340]
  val rtloCheck2 = summon[Rtlo[LibV1, (-3)] =:= 24346]
