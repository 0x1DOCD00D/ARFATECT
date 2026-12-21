package arfatect.mut.oh.M1_local_ssa

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0090_OpenHolesRTLO:
  type LibV1[U <: Int] <: Int = (U < 2) match { case true => (U + 7); case false => ((U < 13) match { case true => ((U * 3) - 9); case false => (SafeDiv[U, 3] + 4) }) }
  type PostLoop[J <: Int, Res <: Int, Y <: Int] <: Int = (J < 3) match { case true => ((SafeMod[Res + Y, 2] == 0) match { case true => PostLoop[J + 1, (Res + Y) + 5, Y]; case false => PostLoop[J + 1, Res - 1, Y] }); case false => Res }
  type Post[M <: Int, Y <: Int] = PostLoop[0, M + (-3), Y]
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = Post[Lib[76], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, (-7)] =:= 21]
  val rtloCheck1 = summon[Rtlo[LibV1, (-3)] =:= 29]
  val rtloCheck2 = summon[Rtlo[LibV1, 3] =:= 41]
