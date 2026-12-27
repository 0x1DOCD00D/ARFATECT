package arfatect.mut.oh.M4a_upstream_shell

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0226_OpenHolesRTLO:
  type LibV1[U <: Int] = ((SafeMod[((U * 2) + 3), 5] * 4) + 2)
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > 18) match { case true => (((M * 2) + (Y * 2)) + (-4)); case false => (((M * 2) - SafeMod[Y, 5]) + 5) }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = Post[Lib[30004], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, 1] =:= 16]
  val rtloCheck1 = summon[Rtlo[LibV1, 5] =:= 17]
  val rtloCheck2 = summon[Rtlo[LibV1, 8] =:= 14]
