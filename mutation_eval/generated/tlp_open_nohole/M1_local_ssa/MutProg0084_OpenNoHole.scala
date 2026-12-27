package arfatect.mut.onh.M1_local_ssa

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0084_OpenNoHole:
  type LibV1[U <: Int] <: Int = (U > 23) match { case true => ((U * (-2)) - 3); case false => ((U * 2) + 2) }
  type PrepLoop[I <: Int, Acc <: Int, Step <: Int] <: Int = (I < 23) match { case true => ((SafeMod[Acc, 3] == 0) match { case true => PrepLoop[I + 1, (Acc + Step) + 6, Step + 1]; case false => PrepLoop[I + 1, Acc - 1, Step] }); case false => ((Acc > 7) match { case true => Acc + 3; case false => Acc }) }
  type Prep[X <: Int] = PrepLoop[0, X + 4, 2]
  type PostLoop[J <: Int, Res <: Int, Y <: Int] <: Int = (J < 4) match { case true => ((SafeMod[Res + Y, 2] == 0) match { case true => PostLoop[J + 1, (Res + Y) + 2, Y]; case false => PostLoop[J + 1, Res - 3, Y] }); case false => Res }
  type Post[M <: Int, Y <: Int] = PostLoop[0, M + (-2), Y]
  type MainOpen[X <: Int, Y <: Int] = Post[LibV1[Prep[X]], Y]
  val check0 = summon[MainOpen[3, (-2)] =:= (-290)]
  val check1 = summon[MainOpen[3, 6] =:= (-266)]
  val check2 = summon[MainOpen[3, 11] =:= (-267)]
