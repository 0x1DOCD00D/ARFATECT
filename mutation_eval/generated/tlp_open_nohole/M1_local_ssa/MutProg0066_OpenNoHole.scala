package arfatect.mut.onh.M1_local_ssa

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0066_OpenNoHole:
  type LibV1[U <: Int] <: Int = (U < (-3)) match { case true => (U + 5); case false => ((U < 15) match { case true => ((U * 3) - 5); case false => (SafeDiv[U, 2] + 6) }) }
  type PrepLoop[I <: Int, Acc <: Int, Step <: Int] <: Int = (I < 21) match { case true => ((SafeMod[Acc, 3] == 0) match { case true => PrepLoop[I + 1, (Acc + Step) + 2, Step + 1]; case false => PrepLoop[I + 1, Acc - 2, Step] }); case false => ((Acc > (-3)) match { case true => Acc + 6; case false => Acc }) }
  type Prep[X <: Int] = PrepLoop[0, X + 4, 2]
  type PostLoop[J <: Int, Res <: Int, Y <: Int] <: Int = (J < 3) match { case true => ((SafeMod[Res + Y, 2] == 0) match { case true => PostLoop[J + 1, (Res + Y) + 1, Y]; case false => PostLoop[J + 1, Res - 1, Y] }); case false => Res }
  type Post[M <: Int, Y <: Int] = PostLoop[0, M + 2, Y]
  type MainOpen[X <: Int, Y <: Int] = Post[LibV1[Prep[X]], Y]
  val check0 = summon[MainOpen[2, (-8)] =:= 36]
  val check1 = summon[MainOpen[2, (-7)] =:= 27]
  val check2 = summon[MainOpen[2, 7] =:= 69]
