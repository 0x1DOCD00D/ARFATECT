package arfatect.mut.cnh.M1_local_ssa

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0055_ClosedNoHole:
  type LibV1[U <: Int] <: Int = (U < (-2)) match { case true => (U + 8); case false => ((U < 9) match { case true => ((U * 2) - 7); case false => (SafeDiv[U, 4] + 12) }) }
  type PrepLoop[I <: Int, Acc <: Int, Step <: Int] <: Int = (I < 16) match { case true => ((SafeMod[Acc, 3] == 0) match { case true => PrepLoop[I + 1, (Acc + Step) + 3, Step + 1]; case false => PrepLoop[I + 1, Acc - 1, Step] }); case false => ((Acc > 4) match { case true => Acc + 9; case false => Acc }) }
  type Prep[X <: Int] = PrepLoop[0, X + 2, 1]
  type PostLoop[J <: Int, Res <: Int, Y <: Int] <: Int = (J < 3) match { case true => ((SafeMod[Res + Y, 3] == 0) match { case true => PostLoop[J + 1, (Res + Y) + 2, Y]; case false => PostLoop[J + 1, Res - 2, Y] }); case false => Res }
  type Post[M <: Int, Y <: Int] = PostLoop[0, M + 3, Y]
  type MainOpen[X <: Int, Y <: Int] = Post[LibV1[Prep[X]], Y]
  type MainClosed = MainOpen[5, 3]
  val check0 = summon[MainClosed =:= 33]
