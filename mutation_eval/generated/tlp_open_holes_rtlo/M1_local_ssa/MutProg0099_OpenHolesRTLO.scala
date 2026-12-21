package arfatect.mut.oh.M1_local_ssa

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0099_OpenHolesRTLO:
  type LibV1[U <: Int] = ((SafeMod[((U * 2) + 5), 9] * 4) + 0)
  type PostLoop[J <: Int, Res <: Int, Y <: Int] <: Int = (J < 4) match { case true => ((SafeMod[Res + Y, 2] == 0) match { case true => PostLoop[J + 1, (Res + Y) + 3, Y]; case false => PostLoop[J + 1, Res - 2, Y] }); case false => Res }
  type Post[M <: Int, Y <: Int] = PostLoop[0, M + 6, Y]
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = Post[Lib[137], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, (-6)] =:= (-3)]
  val rtloCheck1 = summon[Rtlo[LibV1, (-1)] =:= (-2)]
  val rtloCheck2 = summon[Rtlo[LibV1, 3] =:= (-2)]
