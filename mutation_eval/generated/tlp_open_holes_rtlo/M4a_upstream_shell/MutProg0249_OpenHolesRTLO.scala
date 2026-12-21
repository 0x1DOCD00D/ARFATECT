package arfatect.mut.oh.M4a_upstream_shell

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0249_OpenHolesRTLO:
  type LibV1[U <: Int] = ((SafeMod[((U * 3) + 4), 7] * 4) + (-4))
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > 10) match { case true => (((M * 3) + (Y * 2)) + 6); case false => (((M * 2) - SafeMod[Y, 2]) + 8) }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = Post[Lib[601], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, 5] =:= 7]
  val rtloCheck1 = summon[Rtlo[LibV1, 7] =:= 7]
  val rtloCheck2 = summon[Rtlo[LibV1, 15] =:= 36]
