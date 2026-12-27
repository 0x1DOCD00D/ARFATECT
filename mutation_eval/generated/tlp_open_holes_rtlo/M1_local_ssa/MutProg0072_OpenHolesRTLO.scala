package arfatect.mut.oh.M1_local_ssa

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0072_OpenHolesRTLO:
  type LibV1[U <: Int] <: Int = (U < 4) match { case true => (U + 7); case false => ((U < 13) match { case true => ((U * 2) - 4); case false => (SafeDiv[U, 4] + 8) }) }
  type PostLoop[J <: Int, Res <: Int, Y <: Int] <: Int = (J < 4) match { case true => ((SafeMod[Res + Y, 2] == 0) match { case true => PostLoop[J + 1, (Res + Y) + 3, Y]; case false => PostLoop[J + 1, Res - 3, Y] }); case false => Res }
  type Post[M <: Int, Y <: Int] = PostLoop[0, M + 2, Y]
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = Post[Lib[76], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, (-1)] =:= 37]
  val rtloCheck1 = summon[Rtlo[LibV1, 9] =:= 77]
  val rtloCheck2 = summon[Rtlo[LibV1, 15] =:= 101]
