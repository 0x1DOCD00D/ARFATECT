package arfatect.mut.oh.M1_local_ssa

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0061_OpenHolesRTLO:
  type LibV1[U <: Int] = (SafeDiv[((U + 3) * 3), 2] - 9)
  type PostLoop[J <: Int, Res <: Int, Y <: Int] <: Int = (J < 4) match { case true => ((SafeMod[Res + Y, 2] == 0) match { case true => PostLoop[J + 1, (Res + Y) + 2, Y]; case false => PostLoop[J + 1, Res - 3, Y] }); case false => Res }
  type Post[M <: Int, Y <: Int] = PostLoop[0, M + (-3), Y]
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = Post[Lib[155], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, (-8)] =:= 204]
  val rtloCheck1 = summon[Rtlo[LibV1, 4] =:= 240]
  val rtloCheck2 = summon[Rtlo[LibV1, 11] =:= 245]
