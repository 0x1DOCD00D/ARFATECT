package arfatect.mut.onh.M1_local_ssa

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0057_OpenNoHole:
  type LibV1[U <: Int] <: Int = (U < (-1)) match { case true => (U + 10); case false => ((U < 11) match { case true => ((U * 3) - 6); case false => (SafeDiv[U, 3] + 8) }) }
  type PrepLoop[I <: Int, Acc <: Int, Step <: Int] <: Int = (I < 26) match { case true => ((SafeMod[Acc, 3] == 0) match { case true => PrepLoop[I + 1, (Acc + Step) + 1, Step + 1]; case false => PrepLoop[I + 1, Acc - 2, Step] }); case false => ((Acc > 12) match { case true => Acc + 5; case false => Acc }) }
  type Prep[X <: Int] = PrepLoop[0, X + 6, 2]
  type PostLoop[J <: Int, Res <: Int, Y <: Int] <: Int = (J < 4) match { case true => ((SafeMod[Res + Y, 2] == 0) match { case true => PostLoop[J + 1, (Res + Y) + 4, Y]; case false => PostLoop[J + 1, Res - 3, Y] }); case false => Res }
  type Post[M <: Int, Y <: Int] = PostLoop[0, M + (-2), Y]
  type MainOpen[X <: Int, Y <: Int] = Post[LibV1[Prep[X]], Y]
  val check0 = summon[MainOpen[3, 10] =:= 86]
  val check1 = summon[MainOpen[3, 12] =:= 92]
  val check2 = summon[MainOpen[3, 13] =:= 75]
