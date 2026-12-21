package arfatect.mut.oh.M1_local_ssa

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0068_OpenHolesRTLO:
  type LibV1[U <: Int] = ((SafeMod[((U * 3) + 7), 5] * 2) + 7)
  type PostLoop[J <: Int, Res <: Int, Y <: Int] <: Int = (J < 2) match { case true => ((SafeMod[Res + Y, 2] == 0) match { case true => PostLoop[J + 1, (Res + Y) + 1, Y]; case false => PostLoop[J + 1, Res - 4, Y] }); case false => Res }
  type Post[M <: Int, Y <: Int] = PostLoop[0, M + 0, Y]
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = Post[Lib[182], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, (-7)] =:= 1]
  val rtloCheck1 = summon[Rtlo[LibV1, 3] =:= 21]
  val rtloCheck2 = summon[Rtlo[LibV1, 10] =:= 5]
