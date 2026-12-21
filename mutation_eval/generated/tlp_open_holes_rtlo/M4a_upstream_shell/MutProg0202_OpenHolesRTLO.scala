package arfatect.mut.oh.M4a_upstream_shell

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0202_OpenHolesRTLO:
  type LibV1[U <: Int] <: Int = (U > 15) match { case true => ((U * 2) - 12); case false => ((U * 2) + 9) }
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > 9) match { case true => (((M * (-1)) + (Y * 1)) + (-2)); case false => (((M * 1) - SafeMod[Y, 2]) + 7) }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = Post[Lib[15010], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, (-6)] =:= (-30016)]
  val rtloCheck1 = summon[Rtlo[LibV1, 11] =:= (-29999)]
  val rtloCheck2 = summon[Rtlo[LibV1, 13] =:= (-29997)]
