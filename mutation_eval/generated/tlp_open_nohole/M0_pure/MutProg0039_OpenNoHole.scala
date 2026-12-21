package arfatect.mut.onh.M0_pure

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0039_OpenNoHole:
  type LibV1[U <: Int] <: Int = (U < 1) match { case true => (U + 8); case false => ((U < 17) match { case true => ((U * 2) - 8); case false => (SafeDiv[U, 3] + 5) }) }
  type PrepRec[K <: Int, Acc <: Int] <: Int = (K <= 0) match { case true => Acc; case false => ((SafeMod[Acc, 2] == 0) match { case true => PrepRec[K - 1, (Acc + K) + 4]; case false => PrepRec[K - 1, Acc - 1] }) }
  type Prep[X <: Int] <: Int = Tuple1[PrepRec[26, (X * 2) + (-4)]] match { case Tuple1[r] => r + SafeDiv[r, 3] }
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > (-9)) match { case true => (((M * 3) + (Y * 1)) + 3); case false => (((M * 1) - SafeMod[Y, 3]) + (-4)) }
  type MainOpen[X <: Int, Y <: Int] = Post[LibV1[Prep[X]], Y]
  val check0 = summon[MainOpen[4, (-6)] =:= 336]
  val check1 = summon[MainOpen[4, (-5)] =:= 337]
  val check2 = summon[MainOpen[4, 0] =:= 342]
