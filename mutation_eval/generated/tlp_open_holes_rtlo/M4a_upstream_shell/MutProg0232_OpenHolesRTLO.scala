package arfatect.mut.oh.M4a_upstream_shell

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0232_OpenHolesRTLO:
  type LibV1[U <: Int] <: Int = (U > 24) match { case true => ((U * 3) - 12); case false => ((U * 2) + 1) }
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > 11) match { case true => (((M * 3) + (Y * (-2))) + 4); case false => (((M * 2) - SafeMod[Y, 2]) + 0) }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = Post[Lib[3896], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, 6] =:= 35020]
  val rtloCheck1 = summon[Rtlo[LibV1, 7] =:= 35018]
  val rtloCheck2 = summon[Rtlo[LibV1, 12] =:= 35008]
