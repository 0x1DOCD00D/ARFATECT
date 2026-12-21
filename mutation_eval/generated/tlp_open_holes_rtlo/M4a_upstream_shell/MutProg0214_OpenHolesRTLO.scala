package arfatect.mut.oh.M4a_upstream_shell

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0214_OpenHolesRTLO:
  type LibV1[U <: Int] = (SafeDiv[((U + 10) * 5), 2] - 8)
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > 0) match { case true => (((M * 2) + (Y * 1)) + (-2)); case false => (((M * 2) - SafeMod[Y, 3]) + 1) }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = Post[Lib[100988], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, 0] =:= 504972]
  val rtloCheck1 = summon[Rtlo[LibV1, 4] =:= 504976]
  val rtloCheck2 = summon[Rtlo[LibV1, 8] =:= 504980]
