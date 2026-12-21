package arfatect.mut.onh.M1_local_ssa

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0080_OpenNoHole:
  type LibV1[U <: Int] <: Int = (U < 1) match { case true => (U + 10); case false => ((U < 16) match { case true => ((U * 3) - 2); case false => (SafeDiv[U, 3] + 4) }) }
  type PrepLoop[I <: Int, Acc <: Int, Step <: Int] <: Int = (I < 17) match { case true => ((SafeMod[Acc, 2] == 0) match { case true => PrepLoop[I + 1, (Acc + Step) + 1, Step + 1]; case false => PrepLoop[I + 1, Acc - 3, Step] }); case false => ((Acc > 4) match { case true => Acc + 3; case false => Acc }) }
  type Prep[X <: Int] = PrepLoop[0, X + 0, 3]
  type PostLoop[J <: Int, Res <: Int, Y <: Int] <: Int = (J < 3) match { case true => ((SafeMod[Res + Y, 2] == 0) match { case true => PostLoop[J + 1, (Res + Y) + 5, Y]; case false => PostLoop[J + 1, Res - 2, Y] }); case false => Res }
  type Post[M <: Int, Y <: Int] = PostLoop[0, M + 6, Y]
  type MainOpen[X <: Int, Y <: Int] = Post[LibV1[Prep[X]], Y]
  val check0 = summon[MainOpen[5, (-2)] =:= 33]
  val check1 = summon[MainOpen[5, 6] =:= 33]
  val check2 = summon[MainOpen[5, 7] =:= 75]
