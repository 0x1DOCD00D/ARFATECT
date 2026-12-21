package arfatect.mut.onh.M1_local_ssa

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0095_OpenNoHole:
  type LibV1[U <: Int] <: Int = (U > 11) match { case true => ((U * (-2)) - 8); case false => ((U * 1) + 6) }
  type PrepLoop[I <: Int, Acc <: Int, Step <: Int] <: Int = (I < 28) match { case true => ((SafeMod[Acc, 2] == 0) match { case true => PrepLoop[I + 1, (Acc + Step) + 1, Step + 1]; case false => PrepLoop[I + 1, Acc - 4, Step] }); case false => ((Acc > 18) match { case true => Acc + 7; case false => Acc }) }
  type Prep[X <: Int] = PrepLoop[0, X + (-1), 1]
  type PostLoop[J <: Int, Res <: Int, Y <: Int] <: Int = (J < 4) match { case true => ((SafeMod[Res + Y, 2] == 0) match { case true => PostLoop[J + 1, (Res + Y) + 5, Y]; case false => PostLoop[J + 1, Res - 3, Y] }); case false => Res }
  type Post[M <: Int, Y <: Int] = PostLoop[0, M + (-1), Y]
  type MainOpen[X <: Int, Y <: Int] = Post[LibV1[Prep[X]], Y]
  val check0 = summon[MainOpen[8, (-5)] =:= (-103)]
  val check1 = summon[MainOpen[8, (-3)] =:= (-97)]
  val check2 = summon[MainOpen[8, 10] =:= (-76)]
