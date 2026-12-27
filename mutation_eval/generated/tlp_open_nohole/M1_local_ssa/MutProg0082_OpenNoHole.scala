package arfatect.mut.onh.M1_local_ssa

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0082_OpenNoHole:
  type LibV1[U <: Int] <: Int = (U < (-1)) match { case true => (U + 3); case false => ((U < 14) match { case true => ((U * 2) - 3); case false => (SafeDiv[U, 2] + 12) }) }
  type PrepLoop[I <: Int, Acc <: Int, Step <: Int] <: Int = (I < 12) match { case true => ((SafeMod[Acc, 2] == 0) match { case true => PrepLoop[I + 1, (Acc + Step) + 5, Step + 1]; case false => PrepLoop[I + 1, Acc - 4, Step] }); case false => ((Acc > (-4)) match { case true => Acc + 2; case false => Acc }) }
  type Prep[X <: Int] = PrepLoop[0, X + 4, 1]
  type PostLoop[J <: Int, Res <: Int, Y <: Int] <: Int = (J < 2) match { case true => ((SafeMod[Res + Y, 3] == 0) match { case true => PostLoop[J + 1, (Res + Y) + 3, Y]; case false => PostLoop[J + 1, Res - 4, Y] }); case false => Res }
  type Post[M <: Int, Y <: Int] = PostLoop[0, M + 0, Y]
  type MainOpen[X <: Int, Y <: Int] = Post[LibV1[Prep[X]], Y]
  val check0 = summon[MainOpen[9, (-3)] =:= (-36)]
  val check1 = summon[MainOpen[9, (-1)] =:= (-34)]
  val check2 = summon[MainOpen[9, 9] =:= (-24)]
