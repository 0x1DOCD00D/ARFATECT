package arfatect.mut.oh.M1_local_ssa

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0050_OpenHolesRTLO:
  type LibV1[U <: Int] = ((SafeMod[((U * 3) + 4), 7] * 3) + 3)
  type PostLoop[J <: Int, Res <: Int, Y <: Int] <: Int = (J < 2) match { case true => ((SafeMod[Res + Y, 3] == 0) match { case true => PostLoop[J + 1, (Res + Y) + 5, Y]; case false => PostLoop[J + 1, Res - 4, Y] }); case false => Res }
  type Post[M <: Int, Y <: Int] = PostLoop[0, M + 8, Y]
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = Post[Lib[81], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, (-5)] =:= 17]
  val rtloCheck1 = summon[Rtlo[LibV1, 4] =:= 35]
  val rtloCheck2 = summon[Rtlo[LibV1, 5] =:= 23]
