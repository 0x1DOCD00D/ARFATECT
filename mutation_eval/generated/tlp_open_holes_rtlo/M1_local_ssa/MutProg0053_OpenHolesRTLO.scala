package arfatect.mut.oh.M1_local_ssa

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0053_OpenHolesRTLO:
  type LibV1[U <: Int] <: Int = (U < 0) match { case true => (U + 2); case false => ((U < 14) match { case true => ((U * 3) - 3); case false => (SafeDiv[U, 3] + 12) }) }
  type PostLoop[J <: Int, Res <: Int, Y <: Int] <: Int = (J < 5) match { case true => ((SafeMod[Res + Y, 3] == 0) match { case true => PostLoop[J + 1, (Res + Y) + 4, Y]; case false => PostLoop[J + 1, Res - 3, Y] }); case false => Res }
  type Post[M <: Int, Y <: Int] = PostLoop[0, M + 0, Y]
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = Post[Lib[91], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, 5] =:= 27]
  val rtloCheck1 = summon[Rtlo[LibV1, 11] =:= 27]
  val rtloCheck2 = summon[Rtlo[LibV1, 13] =:= 27]
