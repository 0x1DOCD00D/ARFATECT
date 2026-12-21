package arfatect.mut.onh.M1_local_ssa

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0078_OpenNoHole:
  type LibV1[U <: Int] <: Int = (U < 4) match { case true => (U + 8); case false => ((U < 17) match { case true => ((U * 2) - 2); case false => (SafeDiv[U, 2] + 5) }) }
  type PrepLoop[I <: Int, Acc <: Int, Step <: Int] <: Int = (I < 22) match { case true => ((SafeMod[Acc, 2] == 0) match { case true => PrepLoop[I + 1, (Acc + Step) + 4, Step + 1]; case false => PrepLoop[I + 1, Acc - 4, Step] }); case false => ((Acc > 8) match { case true => Acc + 5; case false => Acc }) }
  type Prep[X <: Int] = PrepLoop[0, X + 4, 4]
  type PostLoop[J <: Int, Res <: Int, Y <: Int] <: Int = (J < 5) match { case true => ((SafeMod[Res + Y, 2] == 0) match { case true => PostLoop[J + 1, (Res + Y) + 1, Y]; case false => PostLoop[J + 1, Res - 4, Y] }); case false => Res }
  type Post[M <: Int, Y <: Int] = PostLoop[0, M + 4, Y]
  type MainOpen[X <: Int, Y <: Int] = Post[LibV1[Prep[X]], Y]
  val check0 = summon[MainOpen[8, (-4)] =:= (-59)]
  val check1 = summon[MainOpen[8, 4] =:= (-59)]
  val check2 = summon[MainOpen[8, 15] =:= 41]
