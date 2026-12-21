package arfatect.mut.onh.M0_pure

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0037_OpenNoHole:
  type LibV1[U <: Int] <: Int = (U < 5) match { case true => (U + 10); case false => ((U < 12) match { case true => ((U * 3) - 9); case false => (SafeDiv[U, 4] + 5) }) }
  type PrepRec[K <: Int, Acc <: Int] <: Int = (K <= 0) match { case true => Acc; case false => ((SafeMod[Acc, 3] == 0) match { case true => PrepRec[K - 1, (Acc + K) + 1]; case false => PrepRec[K - 1, Acc - 5] }) }
  type Prep[X <: Int] <: Int = Tuple1[PrepRec[14, (X * 3) + (-4)]] match { case Tuple1[r] => r + SafeDiv[r, 2] }
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > 16) match { case true => (((M * (-1)) + (Y * (-2))) + (-3)); case false => (((M * 1) - SafeMod[Y, 3]) + (-4)) }
  type MainOpen[X <: Int, Y <: Int] = Post[LibV1[Prep[X]], Y]
  val check0 = summon[MainOpen[10, (-6)] =:= (-22)]
  val check1 = summon[MainOpen[10, 7] =:= (-48)]
  val check2 = summon[MainOpen[10, 12] =:= (-58)]
