package arfatect.mut.oh.M1_local_ssa

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0080_OpenHolesRTLO:
  type LibV1[U <: Int] <: Int = (U < 1) match { case true => (U + 10); case false => ((U < 16) match { case true => ((U * 3) - 2); case false => (SafeDiv[U, 3] + 4) }) }
  type PostLoop[J <: Int, Res <: Int, Y <: Int] <: Int = (J < 3) match { case true => ((SafeMod[Res + Y, 2] == 0) match { case true => PostLoop[J + 1, (Res + Y) + 5, Y]; case false => PostLoop[J + 1, Res - 2, Y] }); case false => Res }
  type Post[M <: Int, Y <: Int] = PostLoop[0, M + 6, Y]
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = Post[Lib[89], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, (-2)] =:= 33]
  val rtloCheck1 = summon[Rtlo[LibV1, 6] =:= 33]
  val rtloCheck2 = summon[Rtlo[LibV1, 7] =:= 75]
