package arfatect.mut.oh.M4a_upstream_shell

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0221_OpenHolesRTLO:
  type LibV1[U <: Int] <: Int = (U > 2) match { case true => ((U * 2) - 3); case false => ((U * 2) + 12) }
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > (-8)) match { case true => (((M * 2) + (Y * 2)) + (-7)); case false => (((M * 1) - SafeMod[Y, 3]) + 6) }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = Post[Lib[2599], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, (-1)] =:= 10381]
  val rtloCheck1 = summon[Rtlo[LibV1, 2] =:= 10387]
  val rtloCheck2 = summon[Rtlo[LibV1, 15] =:= 10413]
