package arfatect.mut.oh.M4a_upstream_shell

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0209_OpenHolesRTLO:
  type LibV1[U <: Int] <: Int = (U > 19) match { case true => ((U * (-2)) - 14); case false => ((U * 2) + 9) }
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > 5) match { case true => (((M * 2) + (Y * 2)) + 2); case false => (((M * 2) - SafeMod[Y, 3]) + 0) }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = Post[Lib[1911], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, (-4)] =:= (-7671)]
  val rtloCheck1 = summon[Rtlo[LibV1, 5] =:= (-7674)]
  val rtloCheck2 = summon[Rtlo[LibV1, 12] =:= (-7672)]
