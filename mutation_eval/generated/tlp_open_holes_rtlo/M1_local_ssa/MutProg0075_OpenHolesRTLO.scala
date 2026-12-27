package arfatect.mut.oh.M1_local_ssa

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0075_OpenHolesRTLO:
  type LibV1[U <: Int] = (SafeDiv[((U + 12) * 4), 2] - 9)
  type PostLoop[J <: Int, Res <: Int, Y <: Int] <: Int = (J < 3) match { case true => ((SafeMod[Res + Y, 2] == 0) match { case true => PostLoop[J + 1, (Res + Y) + 4, Y]; case false => PostLoop[J + 1, Res - 1, Y] }); case false => Res }
  type Post[M <: Int, Y <: Int] = PostLoop[0, M + (-4), Y]
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = Post[Lib[211], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, (-5)] =:= 430]
  val rtloCheck1 = summon[Rtlo[LibV1, (-4)] =:= 432]
  val rtloCheck2 = summon[Rtlo[LibV1, (-2)] =:= 436]
