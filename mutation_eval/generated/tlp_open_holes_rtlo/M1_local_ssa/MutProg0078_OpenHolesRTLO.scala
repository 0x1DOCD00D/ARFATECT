package arfatect.mut.oh.M1_local_ssa

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0078_OpenHolesRTLO:
  type LibV1[U <: Int] <: Int = (U < 4) match { case true => (U + 8); case false => ((U < 17) match { case true => ((U * 2) - 2); case false => (SafeDiv[U, 2] + 5) }) }
  type PostLoop[J <: Int, Res <: Int, Y <: Int] <: Int = (J < 5) match { case true => ((SafeMod[Res + Y, 2] == 0) match { case true => PostLoop[J + 1, (Res + Y) + 1, Y]; case false => PostLoop[J + 1, Res - 4, Y] }); case false => Res }
  type Post[M <: Int, Y <: Int] = PostLoop[0, M + 4, Y]
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = Post[Lib[(-51)], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, (-4)] =:= (-59)]
  val rtloCheck1 = summon[Rtlo[LibV1, 4] =:= (-59)]
  val rtloCheck2 = summon[Rtlo[LibV1, 15] =:= 41]
