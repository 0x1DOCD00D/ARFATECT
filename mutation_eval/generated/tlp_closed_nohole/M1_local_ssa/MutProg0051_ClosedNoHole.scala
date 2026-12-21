package arfatect.mut.cnh.M1_local_ssa

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0051_ClosedNoHole:
  type LibV1[U <: Int] <: Int = (U > 14) match { case true => ((U * 3) - 15); case false => ((U * 3) + 4) }
  type PrepLoop[I <: Int, Acc <: Int, Step <: Int] <: Int = (I < 24) match { case true => ((SafeMod[Acc, 2] == 0) match { case true => PrepLoop[I + 1, (Acc + Step) + 3, Step + 1]; case false => PrepLoop[I + 1, Acc - 4, Step] }); case false => ((Acc > 1) match { case true => Acc + 8; case false => Acc }) }
  type Prep[X <: Int] = PrepLoop[0, X + 7, 5]
  type PostLoop[J <: Int, Res <: Int, Y <: Int] <: Int = (J < 5) match { case true => ((SafeMod[Res + Y, 2] == 0) match { case true => PostLoop[J + 1, (Res + Y) + 5, Y]; case false => PostLoop[J + 1, Res - 3, Y] }); case false => Res }
  type Post[M <: Int, Y <: Int] = PostLoop[0, M + 0, Y]
  type MainOpen[X <: Int, Y <: Int] = Post[LibV1[Prep[X]], Y]
  type MainClosed = MainOpen[8, 0]
  val check0 = summon[MainClosed =:= (-238)]
