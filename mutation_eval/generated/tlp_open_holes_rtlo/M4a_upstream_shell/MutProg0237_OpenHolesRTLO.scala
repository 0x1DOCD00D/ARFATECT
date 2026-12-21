package arfatect.mut.oh.M4a_upstream_shell

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0237_OpenHolesRTLO:
  type LibV1[U <: Int] <: Int = (U < 4) match { case true => (U + 6); case false => ((U < 21) match { case true => ((U * 3) - 3); case false => (SafeDiv[U, 3] + 14) }) }
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > (-9)) match { case true => (((M * 3) + (Y * 1)) + 6); case false => (((M * 1) - SafeMod[Y, 5]) + 8) }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = Post[Lib[120178], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, (-6)] =:= 120219]
  val rtloCheck1 = summon[Rtlo[LibV1, 0] =:= 120225]
  val rtloCheck2 = summon[Rtlo[LibV1, 7] =:= 120232]
