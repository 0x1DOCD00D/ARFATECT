package arfatect.mut.oh.M1_local_ssa

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0088_OpenHolesRTLO:
  type LibV1[U <: Int] = (SafeDiv[((U + 4) * 4), 3] - 4)
  type PostLoop[J <: Int, Res <: Int, Y <: Int] <: Int = (J < 3) match { case true => ((SafeMod[Res + Y, 2] == 0) match { case true => PostLoop[J + 1, (Res + Y) + 5, Y]; case false => PostLoop[J + 1, Res - 1, Y] }); case false => Res }
  type Post[M <: Int, Y <: Int] = PostLoop[0, M + 0, Y]
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = Post[Lib[92], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, (-8)] =:= 117]
  val rtloCheck1 = summon[Rtlo[LibV1, (-7)] =:= 119]
  val rtloCheck2 = summon[Rtlo[LibV1, 15] =:= 163]
