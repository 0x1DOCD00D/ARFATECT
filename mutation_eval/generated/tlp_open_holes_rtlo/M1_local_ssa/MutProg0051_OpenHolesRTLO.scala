package arfatect.mut.oh.M1_local_ssa

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0051_OpenHolesRTLO:
  type LibV1[U <: Int] <: Int = (U > 14) match { case true => ((U * 3) - 15); case false => ((U * 3) + 4) }
  type PostLoop[J <: Int, Res <: Int, Y <: Int] <: Int = (J < 5) match { case true => ((SafeMod[Res + Y, 2] == 0) match { case true => PostLoop[J + 1, (Res + Y) + 5, Y]; case false => PostLoop[J + 1, Res - 3, Y] }); case false => Res }
  type Post[M <: Int, Y <: Int] = PostLoop[0, M + 0, Y]
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = Post[Lib[(-81)], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, 0] =:= (-238)]
  val rtloCheck1 = summon[Rtlo[LibV1, 1] =:= (-209)]
  val rtloCheck2 = summon[Rtlo[LibV1, 6] =:= (-226)]
