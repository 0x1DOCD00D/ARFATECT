package arfatect.mut.oh.M1_local_ssa

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0073_OpenHolesRTLO:
  type LibV1[U <: Int] <: Int = (U < (-1)) match { case true => (U + 9); case false => ((U < 9) match { case true => ((U * 2) - 5); case false => (SafeDiv[U, 2] + 12) }) }
  type PostLoop[J <: Int, Res <: Int, Y <: Int] <: Int = (J < 3) match { case true => ((SafeMod[Res + Y, 3] == 0) match { case true => PostLoop[J + 1, (Res + Y) + 1, Y]; case false => PostLoop[J + 1, Res - 3, Y] }); case false => Res }
  type Post[M <: Int, Y <: Int] = PostLoop[0, M + 7, Y]
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = Post[Lib[137], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, 7] =:= 78]
  val rtloCheck1 = summon[Rtlo[LibV1, 12] =:= 94]
  val rtloCheck2 = summon[Rtlo[LibV1, 13] =:= 78]
