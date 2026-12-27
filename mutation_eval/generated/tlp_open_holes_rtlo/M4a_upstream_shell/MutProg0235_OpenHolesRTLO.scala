package arfatect.mut.oh.M4a_upstream_shell

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0235_OpenHolesRTLO:
  type LibV1[U <: Int] = (SafeDiv[((U + 2) * 5), 2] - 7)
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > 20) match { case true => (((M * 2) + (Y * 2)) + 4); case false => (((M * 2) - SafeMod[Y, 2]) + 0) }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = Post[Lib[461], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, 0] =:= 2304]
  val rtloCheck1 = summon[Rtlo[LibV1, 5] =:= 2314]
  val rtloCheck2 = summon[Rtlo[LibV1, 13] =:= 2330]
