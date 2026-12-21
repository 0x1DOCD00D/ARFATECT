package arfatect.mut.onh.M1_local_ssa

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0076_OpenNoHole:
  type LibV1[U <: Int] = ((SafeMod[((U * 5) + 9), 7] * 2) + 7)
  type PrepLoop[I <: Int, Acc <: Int, Step <: Int] <: Int = (I < 28) match { case true => ((SafeMod[Acc, 2] == 0) match { case true => PrepLoop[I + 1, (Acc + Step) + 1, Step + 1]; case false => PrepLoop[I + 1, Acc - 3, Step] }); case false => ((Acc > 1) match { case true => Acc + 6; case false => Acc }) }
  type Prep[X <: Int] = PrepLoop[0, X + (-2), 5]
  type PostLoop[J <: Int, Res <: Int, Y <: Int] <: Int = (J < 3) match { case true => ((SafeMod[Res + Y, 2] == 0) match { case true => PostLoop[J + 1, (Res + Y) + 4, Y]; case false => PostLoop[J + 1, Res - 1, Y] }); case false => Res }
  type Post[M <: Int, Y <: Int] = PostLoop[0, M + 3, Y]
  type MainOpen[X <: Int, Y <: Int] = Post[LibV1[Prep[X]], Y]
  val check0 = summon[MainOpen[8, 5] =:= 19]
  val check1 = summon[MainOpen[8, 10] =:= 54]
  val check2 = summon[MainOpen[8, 14] =:= 66]
