package arfatect.mut.onh.M1_local_ssa

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0053_OpenNoHole:
  type LibV1[U <: Int] <: Int = (U < 0) match { case true => (U + 2); case false => ((U < 14) match { case true => ((U * 3) - 3); case false => (SafeDiv[U, 3] + 12) }) }
  type PrepLoop[I <: Int, Acc <: Int, Step <: Int] <: Int = (I < 16) match { case true => ((SafeMod[Acc, 3] == 0) match { case true => PrepLoop[I + 1, (Acc + Step) + 5, Step + 1]; case false => PrepLoop[I + 1, Acc - 5, Step] }); case false => ((Acc > 8) match { case true => Acc + 9; case false => Acc }) }
  type Prep[X <: Int] = PrepLoop[0, X + (-3), 3]
  type PostLoop[J <: Int, Res <: Int, Y <: Int] <: Int = (J < 5) match { case true => ((SafeMod[Res + Y, 3] == 0) match { case true => PostLoop[J + 1, (Res + Y) + 4, Y]; case false => PostLoop[J + 1, Res - 3, Y] }); case false => Res }
  type Post[M <: Int, Y <: Int] = PostLoop[0, M + 0, Y]
  type MainOpen[X <: Int, Y <: Int] = Post[LibV1[Prep[X]], Y]
  val check0 = summon[MainOpen[12, 5] =:= 27]
  val check1 = summon[MainOpen[12, 11] =:= 27]
  val check2 = summon[MainOpen[12, 13] =:= 27]
