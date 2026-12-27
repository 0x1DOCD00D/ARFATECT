package arfatect.mut.oh.M1_local_ssa

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0087_OpenHolesRTLO:
  type LibV1[U <: Int] <: Int = (U > 4) match { case true => ((U * (-2)) - 7); case false => ((U * 1) + 11) }
  type PostLoop[J <: Int, Res <: Int, Y <: Int] <: Int = (J < 4) match { case true => ((SafeMod[Res + Y, 3] == 0) match { case true => PostLoop[J + 1, (Res + Y) + 1, Y]; case false => PostLoop[J + 1, Res - 3, Y] }); case false => Res }
  type Post[M <: Int, Y <: Int] = PostLoop[0, M + 2, Y]
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = Post[Lib[142], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, (-8)] =:= (-305)]
  val rtloCheck1 = summon[Rtlo[LibV1, 4] =:= (-293)]
  val rtloCheck2 = summon[Rtlo[LibV1, 5] =:= (-301)]
