package arfatect.mut.onh.M1_local_ssa

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0060_OpenNoHole:
  type LibV1[U <: Int] = ((SafeMod[((U * 3) + 9), 7] * 2) + 2)
  type PrepLoop[I <: Int, Acc <: Int, Step <: Int] <: Int = (I < 28) match { case true => ((SafeMod[Acc, 3] == 0) match { case true => PrepLoop[I + 1, (Acc + Step) + 3, Step + 1]; case false => PrepLoop[I + 1, Acc - 3, Step] }); case false => ((Acc > 17) match { case true => Acc + 8; case false => Acc }) }
  type Prep[X <: Int] = PrepLoop[0, X + 4, 1]
  type PostLoop[J <: Int, Res <: Int, Y <: Int] <: Int = (J < 5) match { case true => ((SafeMod[Res + Y, 3] == 0) match { case true => PostLoop[J + 1, (Res + Y) + 5, Y]; case false => PostLoop[J + 1, Res - 4, Y] }); case false => Res }
  type Post[M <: Int, Y <: Int] = PostLoop[0, M + 3, Y]
  type MainOpen[X <: Int, Y <: Int] = Post[LibV1[Prep[X]], Y]
  val check0 = summon[MainOpen[12, (-6)] =:= (-24)]
  val check1 = summon[MainOpen[12, (-2)] =:= 8]
  val check2 = summon[MainOpen[12, 6] =:= (-12)]
