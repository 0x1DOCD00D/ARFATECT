package arfatect.mut.oh.M1_local_ssa

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0097_OpenHolesRTLO:
  type LibV1[U <: Int] = ((SafeMod[((U * 3) + 11), 9] * 2) + 1)
  type PostLoop[J <: Int, Res <: Int, Y <: Int] <: Int = (J < 3) match { case true => ((SafeMod[Res + Y, 2] == 0) match { case true => PostLoop[J + 1, (Res + Y) + 3, Y]; case false => PostLoop[J + 1, Res - 4, Y] }); case false => Res }
  type Post[M <: Int, Y <: Int] = PostLoop[0, M + (-1), Y]
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = Post[Lib[34], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, 6] =:= 11]
  val rtloCheck1 = summon[Rtlo[LibV1, 11] =:= (-2)]
  val rtloCheck2 = summon[Rtlo[LibV1, 14] =:= 19]
