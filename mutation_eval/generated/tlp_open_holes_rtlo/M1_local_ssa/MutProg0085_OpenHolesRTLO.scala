package arfatect.mut.oh.M1_local_ssa

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0085_OpenHolesRTLO:
  type LibV1[U <: Int] = (SafeDiv[((U + 5) * 3), 3] - 3)
  type PostLoop[J <: Int, Res <: Int, Y <: Int] <: Int = (J < 4) match { case true => ((SafeMod[Res + Y, 3] == 0) match { case true => PostLoop[J + 1, (Res + Y) + 2, Y]; case false => PostLoop[J + 1, Res - 2, Y] }); case false => Res }
  type Post[M <: Int, Y <: Int] = PostLoop[0, M + (-5), Y]
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = Post[Lib[252], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, (-2)] =:= 245]
  val rtloCheck1 = summon[Rtlo[LibV1, 5] =:= 250]
  val rtloCheck2 = summon[Rtlo[LibV1, 8] =:= 253]
