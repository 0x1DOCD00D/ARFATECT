package arfatect.mut.oh.M1_local_ssa

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0093_OpenHolesRTLO:
  type LibV1[U <: Int] <: Int = (U < 3) match { case true => (U + 6); case false => ((U < 19) match { case true => ((U * 3) - 7); case false => (SafeDiv[U, 2] + 13) }) }
  type PostLoop[J <: Int, Res <: Int, Y <: Int] <: Int = (J < 5) match { case true => ((SafeMod[Res + Y, 2] == 0) match { case true => PostLoop[J + 1, (Res + Y) + 2, Y]; case false => PostLoop[J + 1, Res - 3, Y] }); case false => Res }
  type Post[M <: Int, Y <: Int] = PostLoop[0, M + (-3), Y]
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = Post[Lib[70], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, 0] =:= 50]
  val rtloCheck1 = summon[Rtlo[LibV1, 6] =:= 74]
  val rtloCheck2 = summon[Rtlo[LibV1, 8] =:= 82]
