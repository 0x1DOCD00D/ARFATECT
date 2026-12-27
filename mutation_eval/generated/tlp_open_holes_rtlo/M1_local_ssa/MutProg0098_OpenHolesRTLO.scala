package arfatect.mut.oh.M1_local_ssa

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0098_OpenHolesRTLO:
  type LibV1[U <: Int] <: Int = (U < (-2)) match { case true => (U + 10); case false => ((U < 3) match { case true => ((U * 2) - 1); case false => (SafeDiv[U, 3] + 7) }) }
  type PostLoop[J <: Int, Res <: Int, Y <: Int] <: Int = (J < 4) match { case true => ((SafeMod[Res + Y, 3] == 0) match { case true => PostLoop[J + 1, (Res + Y) + 1, Y]; case false => PostLoop[J + 1, Res - 1, Y] }); case false => Res }
  type Post[M <: Int, Y <: Int] = PostLoop[0, M + 5, Y]
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = Post[Lib[42], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, (-3)] =:= 21]
  val rtloCheck1 = summon[Rtlo[LibV1, 4] =:= 34]
  val rtloCheck2 = summon[Rtlo[LibV1, 10] =:= 46]
