package arfatect.mut.ch.M1_local_ssa

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0050_ClosedHoles:
  type LibV1[U <: Int] = ((SafeMod[((U * 3) + 4), 7] * 3) + 3)
  type PrepLoop[I <: Int, Acc <: Int, Step <: Int] <: Int = (I < 24) match { case true => ((SafeMod[Acc, 3] == 0) match { case true => PrepLoop[I + 1, (Acc + Step) + 2, Step + 1]; case false => PrepLoop[I + 1, Acc - 5, Step] }); case false => ((Acc > 2) match { case true => Acc + 5; case false => Acc }) }
  type Prep[X <: Int] = PrepLoop[0, X + 6, 3]
  type PostLoop[J <: Int, Res <: Int, Y <: Int] <: Int = (J < 2) match { case true => ((SafeMod[Res + Y, 3] == 0) match { case true => PostLoop[J + 1, (Res + Y) + 5, Y]; case false => PostLoop[J + 1, Res - 4, Y] }); case false => Res }
  type Post[M <: Int, Y <: Int] = PostLoop[0, M + 8, Y]
  type MainOpenH[Lib[_ <: Int] <: Int, X <: Int, Y <: Int] = Post[Lib[Prep[X]], Y]
  type MainClosedH = MainOpenH[LibV1, 4, (-5)]
  val check0 = summon[MainClosedH =:= 17]
