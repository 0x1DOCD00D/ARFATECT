package arfatect.mut.onh.M1_local_ssa

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0086_OpenNoHole:
  type LibV1[U <: Int] = ((SafeMod[((U * 2) + 9), 11] * 4) + 4)
  type PrepLoop[I <: Int, Acc <: Int, Step <: Int] <: Int = (I < 14) match { case true => ((SafeMod[Acc, 3] == 0) match { case true => PrepLoop[I + 1, (Acc + Step) + 5, Step + 1]; case false => PrepLoop[I + 1, Acc - 1, Step] }); case false => ((Acc > 3) match { case true => Acc + 3; case false => Acc }) }
  type Prep[X <: Int] = PrepLoop[0, X + 7, 4]
  type PostLoop[J <: Int, Res <: Int, Y <: Int] <: Int = (J < 2) match { case true => ((SafeMod[Res + Y, 2] == 0) match { case true => PostLoop[J + 1, (Res + Y) + 2, Y]; case false => PostLoop[J + 1, Res - 1, Y] }); case false => Res }
  type Post[M <: Int, Y <: Int] = PostLoop[0, M + (-1), Y]
  type MainOpen[X <: Int, Y <: Int] = Post[LibV1[Prep[X]], Y]
  val check0 = summon[MainOpen[2, (-2)] =:= 6]
  val check1 = summon[MainOpen[2, 8] =:= 16]
  val check2 = summon[MainOpen[2, 9] =:= 17]
