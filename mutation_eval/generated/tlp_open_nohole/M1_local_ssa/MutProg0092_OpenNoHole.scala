package arfatect.mut.onh.M1_local_ssa

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0092_OpenNoHole:
  type LibV1[U <: Int] <: Int = (U > 12) match { case true => ((U * (-2)) - 2); case false => ((U * 1) + 2) }
  type PrepLoop[I <: Int, Acc <: Int, Step <: Int] <: Int = (I < 12) match { case true => ((SafeMod[Acc, 3] == 0) match { case true => PrepLoop[I + 1, (Acc + Step) + 2, Step + 1]; case false => PrepLoop[I + 1, Acc - 5, Step] }); case false => ((Acc > 17) match { case true => Acc + 8; case false => Acc }) }
  type Prep[X <: Int] = PrepLoop[0, X + 7, 5]
  type PostLoop[J <: Int, Res <: Int, Y <: Int] <: Int = (J < 3) match { case true => ((SafeMod[Res + Y, 3] == 0) match { case true => PostLoop[J + 1, (Res + Y) + 1, Y]; case false => PostLoop[J + 1, Res - 4, Y] }); case false => Res }
  type Post[M <: Int, Y <: Int] = PostLoop[0, M + 4, Y]
  type MainOpen[X <: Int, Y <: Int] = Post[LibV1[Prep[X]], Y]
  val check0 = summon[MainOpen[5, (-7)] =:= (-110)]
  val check1 = summon[MainOpen[5, 10] =:= (-89)]
  val check2 = summon[MainOpen[5, 15] =:= (-84)]
