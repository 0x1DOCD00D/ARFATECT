package arfatect.mut.onh.M1_local_ssa

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0069_OpenNoHole:
  type LibV1[U <: Int] = ((SafeMod[((U * 3) + 10), 5] * 2) + 7)
  type PrepLoop[I <: Int, Acc <: Int, Step <: Int] <: Int = (I < 15) match { case true => ((SafeMod[Acc, 2] == 0) match { case true => PrepLoop[I + 1, (Acc + Step) + 1, Step + 1]; case false => PrepLoop[I + 1, Acc - 3, Step] }); case false => ((Acc > (-4)) match { case true => Acc + 2; case false => Acc }) }
  type Prep[X <: Int] = PrepLoop[0, X + 7, 4]
  type PostLoop[J <: Int, Res <: Int, Y <: Int] <: Int = (J < 4) match { case true => ((SafeMod[Res + Y, 2] == 0) match { case true => PostLoop[J + 1, (Res + Y) + 5, Y]; case false => PostLoop[J + 1, Res - 1, Y] }); case false => Res }
  type Post[M <: Int, Y <: Int] = PostLoop[0, M + 4, Y]
  type MainOpen[X <: Int, Y <: Int] = Post[LibV1[Prep[X]], Y]
  val check0 = summon[MainOpen[10, 7] =:= 61]
  val check1 = summon[MainOpen[10, 11] =:= 77]
  val check2 = summon[MainOpen[10, 12] =:= 45]
