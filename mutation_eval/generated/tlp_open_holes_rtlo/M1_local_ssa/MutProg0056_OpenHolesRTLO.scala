package arfatect.mut.oh.M1_local_ssa

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0056_OpenHolesRTLO:
  type LibV1[U <: Int] <: Int = (U > 14) match { case true => ((U * 2) - 8); case false => ((U * 2) + 9) }
  type PostLoop[J <: Int, Res <: Int, Y <: Int] <: Int = (J < 3) match { case true => ((SafeMod[Res + Y, 2] == 0) match { case true => PostLoop[J + 1, (Res + Y) + 1, Y]; case false => PostLoop[J + 1, Res - 4, Y] }); case false => Res }
  type Post[M <: Int, Y <: Int] = PostLoop[0, M + (-5), Y]
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = Post[Lib[112], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, (-7)] =:= 193]
  val rtloCheck1 = summon[Rtlo[LibV1, (-3)] =:= 205]
  val rtloCheck2 = summon[Rtlo[LibV1, 3] =:= 223]
