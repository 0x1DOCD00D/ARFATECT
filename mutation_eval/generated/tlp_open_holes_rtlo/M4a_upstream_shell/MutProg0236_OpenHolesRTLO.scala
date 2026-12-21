package arfatect.mut.oh.M4a_upstream_shell

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0236_OpenHolesRTLO:
  type LibV1[U <: Int] <: Int = (U > 11) match { case true => ((U * 3) - 7); case false => ((U * 1) + 7) }
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > 13) match { case true => (((M * 3) + (Y * (-2))) + (-3)); case false => (((M * 2) - SafeMod[Y, 5]) + 11) }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = Post[Lib[326], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, 1] =:= 2908]
  val rtloCheck1 = summon[Rtlo[LibV1, 2] =:= 2906]
  val rtloCheck2 = summon[Rtlo[LibV1, 4] =:= 2902]
