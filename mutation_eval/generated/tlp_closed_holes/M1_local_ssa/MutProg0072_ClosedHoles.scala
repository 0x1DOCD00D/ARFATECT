package arfatect.mut.ch.M1_local_ssa

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0072_ClosedHoles:
  type LibV1[U <: Int] <: Int = (U < 4) match { case true => (U + 7); case false => ((U < 13) match { case true => ((U * 2) - 4); case false => (SafeDiv[U, 4] + 8) }) }
  type PrepLoop[I <: Int, Acc <: Int, Step <: Int] <: Int = (I < 18) match { case true => ((SafeMod[Acc, 3] == 0) match { case true => PrepLoop[I + 1, (Acc + Step) + 2, Step + 1]; case false => PrepLoop[I + 1, Acc - 4, Step] }); case false => ((Acc > 8) match { case true => Acc + 4; case false => Acc }) }
  type Prep[X <: Int] = PrepLoop[0, X + (-2), 5]
  type PostLoop[J <: Int, Res <: Int, Y <: Int] <: Int = (J < 4) match { case true => ((SafeMod[Res + Y, 2] == 0) match { case true => PostLoop[J + 1, (Res + Y) + 3, Y]; case false => PostLoop[J + 1, Res - 3, Y] }); case false => Res }
  type Post[M <: Int, Y <: Int] = PostLoop[0, M + 2, Y]
  type MainOpenH[Lib[_ <: Int] <: Int, X <: Int, Y <: Int] = Post[Lib[Prep[X]], Y]
  type MainClosedH = MainOpenH[LibV1, 11, (-1)]
  val check0 = summon[MainClosedH =:= 37]
