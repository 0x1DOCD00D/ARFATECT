package arfatect.mut.onh.M1_local_ssa

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0094_OpenNoHole:
  type LibV1[U <: Int] = ((SafeMod[((U * 5) + 9), 5] * 3) + 8)
  type PrepLoop[I <: Int, Acc <: Int, Step <: Int] <: Int = (I < 25) match { case true => ((SafeMod[Acc, 3] == 0) match { case true => PrepLoop[I + 1, (Acc + Step) + 3, Step + 1]; case false => PrepLoop[I + 1, Acc - 4, Step] }); case false => ((Acc > 1) match { case true => Acc + 3; case false => Acc }) }
  type Prep[X <: Int] = PrepLoop[0, X + 2, 4]
  type PostLoop[J <: Int, Res <: Int, Y <: Int] <: Int = (J < 4) match { case true => ((SafeMod[Res + Y, 3] == 0) match { case true => PostLoop[J + 1, (Res + Y) + 2, Y]; case false => PostLoop[J + 1, Res - 2, Y] }); case false => Res }
  type Post[M <: Int, Y <: Int] = PostLoop[0, M + 4, Y]
  type MainOpen[X <: Int, Y <: Int] = Post[LibV1[Prep[X]], Y]
  val check0 = summon[MainOpen[11, 3] =:= 30]
  val check1 = summon[MainOpen[11, 10] =:= 44]
  val check2 = summon[MainOpen[11, 14] =:= 34]
