package arfatect.mut.oh.M4a_upstream_shell

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0223_OpenHolesRTLO:
  type LibV1[U <: Int] <: Int = (U > 10) match { case true => ((U * 3) - 11); case false => ((U * 1) + 11) }
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > 13) match { case true => (((M * 3) + (Y * (-2))) + (-6)); case false => (((M * 2) - SafeMod[Y, 2]) + 5) }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = Post[Lib[54743], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, 7] =:= 492634]
  val rtloCheck1 = summon[Rtlo[LibV1, 8] =:= 492632]
  val rtloCheck2 = summon[Rtlo[LibV1, 12] =:= 492624]
