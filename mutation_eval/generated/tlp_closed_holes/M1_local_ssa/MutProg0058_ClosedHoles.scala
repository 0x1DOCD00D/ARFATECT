package arfatect.mut.ch.M1_local_ssa

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0058_ClosedHoles:
  type LibV1[U <: Int] <: Int = (U > 1) match { case true => ((U * 3) - 9); case false => ((U * 1) + 3) }
  type PrepLoop[I <: Int, Acc <: Int, Step <: Int] <: Int = (I < 12) match { case true => ((SafeMod[Acc, 2] == 0) match { case true => PrepLoop[I + 1, (Acc + Step) + 1, Step + 1]; case false => PrepLoop[I + 1, Acc - 1, Step] }); case false => ((Acc > 8) match { case true => Acc + 4; case false => Acc }) }
  type Prep[X <: Int] = PrepLoop[0, X + 1, 4]
  type PostLoop[J <: Int, Res <: Int, Y <: Int] <: Int = (J < 2) match { case true => ((SafeMod[Res + Y, 3] == 0) match { case true => PostLoop[J + 1, (Res + Y) + 5, Y]; case false => PostLoop[J + 1, Res - 1, Y] }); case false => Res }
  type Post[M <: Int, Y <: Int] = PostLoop[0, M + 1, Y]
  type MainOpenH[Lib[_ <: Int] <: Int, X <: Int, Y <: Int] = Post[Lib[Prep[X]], Y]
  type MainClosedH = MainOpenH[LibV1, 3, (-6)]
  val check0 = summon[MainClosedH =:= 206]
