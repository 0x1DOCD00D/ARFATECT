package arfatect.mut.oh.M1_local_ssa

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0055_OpenHolesRTLO:
  type LibV1[U <: Int] <: Int = (U < (-2)) match { case true => (U + 8); case false => ((U < 9) match { case true => ((U * 2) - 7); case false => (SafeDiv[U, 4] + 12) }) }
  type PostLoop[J <: Int, Res <: Int, Y <: Int] <: Int = (J < 3) match { case true => ((SafeMod[Res + Y, 3] == 0) match { case true => PostLoop[J + 1, (Res + Y) + 2, Y]; case false => PostLoop[J + 1, Res - 2, Y] }); case false => Res }
  type Post[M <: Int, Y <: Int] = PostLoop[0, M + 3, Y]
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = Post[Lib[68], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, 3] =:= 33]
  val rtloCheck1 = summon[Rtlo[LibV1, 6] =:= 36]
  val rtloCheck2 = summon[Rtlo[LibV1, 12] =:= 42]
