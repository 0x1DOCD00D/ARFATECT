package arfatect.mut.onh.M1_local_ssa

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0077_OpenNoHole:
  type LibV1[U <: Int] <: Int = (U < (-2)) match { case true => (U + 9); case false => ((U < 6) match { case true => ((U * 2) - 4); case false => (SafeDiv[U, 4] + 13) }) }
  type PrepLoop[I <: Int, Acc <: Int, Step <: Int] <: Int = (I < 27) match { case true => ((SafeMod[Acc, 2] == 0) match { case true => PrepLoop[I + 1, (Acc + Step) + 3, Step + 1]; case false => PrepLoop[I + 1, Acc - 4, Step] }); case false => ((Acc > 17) match { case true => Acc + 9; case false => Acc }) }
  type Prep[X <: Int] = PrepLoop[0, X + 0, 3]
  type PostLoop[J <: Int, Res <: Int, Y <: Int] <: Int = (J < 2) match { case true => ((SafeMod[Res + Y, 2] == 0) match { case true => PostLoop[J + 1, (Res + Y) + 3, Y]; case false => PostLoop[J + 1, Res - 1, Y] }); case false => Res }
  type Post[M <: Int, Y <: Int] = PostLoop[0, M + 5, Y]
  type MainOpen[X <: Int, Y <: Int] = Post[LibV1[Prep[X]], Y]
  val check0 = summon[MainOpen[6, (-5)] =:= (-71)]
  val check1 = summon[MainOpen[6, 1] =:= (-59)]
  val check2 = summon[MainOpen[6, 3] =:= (-55)]
