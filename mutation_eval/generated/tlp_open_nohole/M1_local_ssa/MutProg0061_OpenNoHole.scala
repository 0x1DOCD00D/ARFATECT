package arfatect.mut.onh.M1_local_ssa

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0061_OpenNoHole:
  type LibV1[U <: Int] = (SafeDiv[((U + 3) * 3), 2] - 9)
  type PrepLoop[I <: Int, Acc <: Int, Step <: Int] <: Int = (I < 23) match { case true => ((SafeMod[Acc, 2] == 0) match { case true => PrepLoop[I + 1, (Acc + Step) + 2, Step + 1]; case false => PrepLoop[I + 1, Acc - 5, Step] }); case false => ((Acc > 1) match { case true => Acc + 8; case false => Acc }) }
  type Prep[X <: Int] = PrepLoop[0, X + 0, 3]
  type PostLoop[J <: Int, Res <: Int, Y <: Int] <: Int = (J < 4) match { case true => ((SafeMod[Res + Y, 2] == 0) match { case true => PostLoop[J + 1, (Res + Y) + 2, Y]; case false => PostLoop[J + 1, Res - 3, Y] }); case false => Res }
  type Post[M <: Int, Y <: Int] = PostLoop[0, M + (-3), Y]
  type MainOpen[X <: Int, Y <: Int] = Post[LibV1[Prep[X]], Y]
  val check0 = summon[MainOpen[7, (-8)] =:= 204]
  val check1 = summon[MainOpen[7, 4] =:= 240]
  val check2 = summon[MainOpen[7, 11] =:= 245]
