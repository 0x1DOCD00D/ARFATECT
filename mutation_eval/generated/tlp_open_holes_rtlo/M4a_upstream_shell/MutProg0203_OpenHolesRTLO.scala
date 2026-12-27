package arfatect.mut.oh.M4a_upstream_shell

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0203_OpenHolesRTLO:
  type LibV1[U <: Int] = (SafeDiv[((U + 10) * 3), 2] - 2)
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > (-8)) match { case true => (((M * 2) + (Y * (-2))) + 0); case false => (((M * 1) - SafeMod[Y, 2]) + (-2)) }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = Post[Lib[1969], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, (-8)] =:= 5948]
  val rtloCheck1 = summon[Rtlo[LibV1, 10] =:= 5912]
  val rtloCheck2 = summon[Rtlo[LibV1, 13] =:= 5906]
