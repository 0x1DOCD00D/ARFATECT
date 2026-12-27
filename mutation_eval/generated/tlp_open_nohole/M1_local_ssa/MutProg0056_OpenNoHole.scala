package arfatect.mut.onh.M1_local_ssa

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0056_OpenNoHole:
  type LibV1[U <: Int] <: Int = (U > 14) match { case true => ((U * 2) - 8); case false => ((U * 2) + 9) }
  type PrepLoop[I <: Int, Acc <: Int, Step <: Int] <: Int = (I < 21) match { case true => ((SafeMod[Acc, 2] == 0) match { case true => PrepLoop[I + 1, (Acc + Step) + 2, Step + 1]; case false => PrepLoop[I + 1, Acc - 5, Step] }); case false => ((Acc > (-3)) match { case true => Acc + 4; case false => Acc }) }
  type Prep[X <: Int] = PrepLoop[0, X + (-1), 1]
  type PostLoop[J <: Int, Res <: Int, Y <: Int] <: Int = (J < 3) match { case true => ((SafeMod[Res + Y, 2] == 0) match { case true => PostLoop[J + 1, (Res + Y) + 1, Y]; case false => PostLoop[J + 1, Res - 4, Y] }); case false => Res }
  type Post[M <: Int, Y <: Int] = PostLoop[0, M + (-5), Y]
  type MainOpen[X <: Int, Y <: Int] = Post[LibV1[Prep[X]], Y]
  val check0 = summon[MainOpen[11, (-7)] =:= 193]
  val check1 = summon[MainOpen[11, (-3)] =:= 205]
  val check2 = summon[MainOpen[11, 3] =:= 223]
