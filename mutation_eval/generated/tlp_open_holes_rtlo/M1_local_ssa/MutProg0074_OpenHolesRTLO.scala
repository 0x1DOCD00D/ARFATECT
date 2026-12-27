package arfatect.mut.oh.M1_local_ssa

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0074_OpenHolesRTLO:
  type LibV1[U <: Int] = ((SafeMod[((U * 5) + 9), 7] * 4) + 10)
  type PostLoop[J <: Int, Res <: Int, Y <: Int] <: Int = (J < 4) match { case true => ((SafeMod[Res + Y, 2] == 0) match { case true => PostLoop[J + 1, (Res + Y) + 2, Y]; case false => PostLoop[J + 1, Res - 2, Y] }); case false => Res }
  type Post[M <: Int, Y <: Int] = PostLoop[0, M + (-2), Y]
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = Post[Lib[195], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, (-2)] =:= 24]
  val rtloCheck1 = summon[Rtlo[LibV1, 0] =:= 32]
  val rtloCheck2 = summon[Rtlo[LibV1, 5] =:= 16]
