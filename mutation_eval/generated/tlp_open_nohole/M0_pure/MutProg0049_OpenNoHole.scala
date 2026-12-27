package arfatect.mut.onh.M0_pure

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0049_OpenNoHole:
  type LibV1[U <: Int] = ((SafeMod[((U * 3) + 10), 9] * 4) + (-5))
  type PrepRec[K <: Int, Acc <: Int] <: Int = (K <= 0) match { case true => Acc; case false => ((SafeMod[Acc, 3] == 0) match { case true => PrepRec[K - 1, (Acc + K) + 5]; case false => PrepRec[K - 1, Acc - 3] }) }
  type Prep[X <: Int] <: Int = Tuple1[PrepRec[16, (X * 2) + (-1)]] match { case Tuple1[r] => r + SafeDiv[r, 2] }
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > (-2)) match { case true => (((M * (-1)) + (Y * 1)) + 2); case false => (((M * 2) - SafeMod[Y, 2]) + 8) }
  type MainOpen[X <: Int, Y <: Int] = Post[LibV1[Prep[X]], Y]
  val check0 = summon[MainOpen[1, (-6)] =:= (-18)]
  val check1 = summon[MainOpen[1, 10] =:= (-18)]
  val check2 = summon[MainOpen[1, 14] =:= 29]
