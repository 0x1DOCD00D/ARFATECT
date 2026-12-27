package arfatect.mut.onh.M1_local_ssa

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0089_OpenNoHole:
  type LibV1[U <: Int] <: Int = (U > 17) match { case true => ((U * 2) - 3); case false => ((U * 2) + 6) }
  type PrepLoop[I <: Int, Acc <: Int, Step <: Int] <: Int = (I < 25) match { case true => ((SafeMod[Acc, 2] == 0) match { case true => PrepLoop[I + 1, (Acc + Step) + 3, Step + 1]; case false => PrepLoop[I + 1, Acc - 1, Step] }); case false => ((Acc > 4) match { case true => Acc + 4; case false => Acc }) }
  type Prep[X <: Int] = PrepLoop[0, X + (-2), 3]
  type PostLoop[J <: Int, Res <: Int, Y <: Int] <: Int = (J < 3) match { case true => ((SafeMod[Res + Y, 2] == 0) match { case true => PostLoop[J + 1, (Res + Y) + 1, Y]; case false => PostLoop[J + 1, Res - 2, Y] }); case false => Res }
  type Post[M <: Int, Y <: Int] = PostLoop[0, M + (-3), Y]
  type MainOpen[X <: Int, Y <: Int] = Post[LibV1[Prep[X]], Y]
  val check0 = summon[MainOpen[7, (-4)] =:= 419]
  val check1 = summon[MainOpen[7, (-2)] =:= 421]
  val check2 = summon[MainOpen[7, 3] =:= 420]
