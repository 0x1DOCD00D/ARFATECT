package arfatect.mut.oh.M4a_upstream_shell

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0217_OpenHolesRTLO:
  type LibV1[U <: Int] = ((SafeMod[((U * 5) + 9), 9] * 2) + (-2))
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > (-9)) match { case true => (((M * 2) + (Y * (-2))) + (-7)); case false => (((M * 2) - SafeMod[Y, 3]) + (-2)) }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = Post[Lib[860], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, (-7)] =:= 31]
  val rtloCheck1 = summon[Rtlo[LibV1, 2] =:= 13]
  val rtloCheck2 = summon[Rtlo[LibV1, 14] =:= (-11)]
