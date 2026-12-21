package arfatect.mut.oh.M1_local_ssa

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0059_OpenHolesRTLO:
  type LibV1[U <: Int] <: Int = (U < 3) match { case true => (U + 10); case false => ((U < 8) match { case true => ((U * 3) - 9); case false => (SafeDiv[U, 2] + 12) }) }
  type PostLoop[J <: Int, Res <: Int, Y <: Int] <: Int = (J < 4) match { case true => ((SafeMod[Res + Y, 3] == 0) match { case true => PostLoop[J + 1, (Res + Y) + 3, Y]; case false => PostLoop[J + 1, Res - 4, Y] }); case false => Res }
  type Post[M <: Int, Y <: Int] = PostLoop[0, M + 1, Y]
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = Post[Lib[95], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, (-8)] =:= 42]
  val rtloCheck1 = summon[Rtlo[LibV1, 4] =:= 66]
  val rtloCheck2 = summon[Rtlo[LibV1, 15] =:= 132]
