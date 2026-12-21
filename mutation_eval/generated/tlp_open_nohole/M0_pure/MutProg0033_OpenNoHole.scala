package arfatect.mut.onh.M0_pure

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0033_OpenNoHole:
  type LibV1[U <: Int] = (SafeDiv[((U + 8) * 5), 3] - (-5))
  type PrepRec[K <: Int, Acc <: Int] <: Int = (K <= 0) match { case true => Acc; case false => ((SafeMod[Acc, 2] == 0) match { case true => PrepRec[K - 1, (Acc + K) + 5]; case false => PrepRec[K - 1, Acc - 4] }) }
  type Prep[X <: Int] <: Int = Tuple1[PrepRec[22, (X * 2) + (-1)]] match { case Tuple1[r] => r + SafeDiv[r, 3] }
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > (-1)) match { case true => (((M * (-1)) + (Y * 1)) + 9); case false => (((M * 2) - SafeMod[Y, 2]) + 9) }
  type MainOpen[X <: Int, Y <: Int] = Post[LibV1[Prep[X]], Y]
  val check0 = summon[MainOpen[12, (-3)] =:= (-240)]
  val check1 = summon[MainOpen[12, 5] =:= (-242)]
  val check2 = summon[MainOpen[12, 8] =:= (-241)]
