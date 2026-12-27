package arfatect.mut.onh.M1_local_ssa

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0093_OpenNoHole:
  type LibV1[U <: Int] <: Int = (U < 3) match { case true => (U + 6); case false => ((U < 19) match { case true => ((U * 3) - 7); case false => (SafeDiv[U, 2] + 13) }) }
  type PrepLoop[I <: Int, Acc <: Int, Step <: Int] <: Int = (I < 13) match { case true => ((SafeMod[Acc, 3] == 0) match { case true => PrepLoop[I + 1, (Acc + Step) + 5, Step + 1]; case false => PrepLoop[I + 1, Acc - 4, Step] }); case false => ((Acc > 2) match { case true => Acc + 4; case false => Acc }) }
  type Prep[X <: Int] = PrepLoop[0, X + (-2), 4]
  type PostLoop[J <: Int, Res <: Int, Y <: Int] <: Int = (J < 5) match { case true => ((SafeMod[Res + Y, 2] == 0) match { case true => PostLoop[J + 1, (Res + Y) + 2, Y]; case false => PostLoop[J + 1, Res - 3, Y] }); case false => Res }
  type Post[M <: Int, Y <: Int] = PostLoop[0, M + (-3), Y]
  type MainOpen[X <: Int, Y <: Int] = Post[LibV1[Prep[X]], Y]
  val check0 = summon[MainOpen[8, 0] =:= 50]
  val check1 = summon[MainOpen[8, 6] =:= 74]
  val check2 = summon[MainOpen[8, 8] =:= 82]
