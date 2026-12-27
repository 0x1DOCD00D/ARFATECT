package arfatect.mut.oh.M1_local_ssa

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0066_OpenHolesRTLO:
  type LibV1[U <: Int] <: Int = (U < (-3)) match { case true => (U + 5); case false => ((U < 15) match { case true => ((U * 3) - 5); case false => (SafeDiv[U, 2] + 6) }) }
  type PostLoop[J <: Int, Res <: Int, Y <: Int] <: Int = (J < 3) match { case true => ((SafeMod[Res + Y, 2] == 0) match { case true => PostLoop[J + 1, (Res + Y) + 1, Y]; case false => PostLoop[J + 1, Res - 1, Y] }); case false => Res }
  type Post[M <: Int, Y <: Int] = PostLoop[0, M + 2, Y]
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = Post[Lib[75], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, (-8)] =:= 36]
  val rtloCheck1 = summon[Rtlo[LibV1, (-7)] =:= 27]
  val rtloCheck2 = summon[Rtlo[LibV1, 7] =:= 69]
