package arfatect.mut.oh.M4a_upstream_shell

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0210_OpenHolesRTLO:
  type LibV1[U <: Int] <: Int = (U < (-1)) match { case true => (U + 3); case false => ((U < 14) match { case true => ((U * 2) - 4); case false => (SafeDiv[U, 2] + 8) }) }
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > (-7)) match { case true => (((M * 3) + (Y * 2)) + (-7)); case false => (((M * 2) - SafeMod[Y, 5]) + (-3)) }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = Post[Lib[5486], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, 0] =:= 8246]
  val rtloCheck1 = summon[Rtlo[LibV1, 2] =:= 8250]
  val rtloCheck2 = summon[Rtlo[LibV1, 10] =:= 8266]
