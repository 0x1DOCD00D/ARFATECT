package arfatect.mut.oh.M4a_upstream_shell

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0219_OpenHolesRTLO:
  type LibV1[U <: Int] = (SafeDiv[((U + 14) * 3), 3] - (-5))
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > 9) match { case true => (((M * 2) + (Y * 2)) + (-5)); case false => (((M * 1) - SafeMod[Y, 3]) + 7) }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = Post[Lib[5486], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, (-8)] =:= 10989]
  val rtloCheck1 = summon[Rtlo[LibV1, (-3)] =:= 10999]
  val rtloCheck2 = summon[Rtlo[LibV1, 7] =:= 11019]
