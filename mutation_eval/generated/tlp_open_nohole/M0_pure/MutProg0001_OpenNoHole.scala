package arfatect.mut.onh.M0_pure

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0001_OpenNoHole:
  type LibV1[U <: Int] <: Int = (U < 3) match { case true => (U + 5); case false => ((U < 9) match { case true => ((U * 2) - 3); case false => (SafeDiv[U, 3] + 3) }) }
  type PrepRec[K <: Int, Acc <: Int] <: Int = (K <= 0) match { case true => Acc; case false => ((SafeMod[Acc, 3] == 0) match { case true => PrepRec[K - 1, (Acc + K) + 1]; case false => PrepRec[K - 1, Acc - 5] }) }
  type Prep[X <: Int] <: Int = Tuple1[PrepRec[18, (X * 2) + (-2)]] match { case Tuple1[r] => r + SafeDiv[r, 3] }
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > 13) match { case true => (((M * 2) + (Y * 2)) + (-4)); case false => (((M * 1) - SafeMod[Y, 3]) + (-2)) }
  type MainOpen[X <: Int, Y <: Int] = Post[LibV1[Prep[X]], Y]
  val check0 = summon[MainOpen[4, (-8)] =:= 9]
  val check1 = summon[MainOpen[4, (-7)] =:= 8]
  val check2 = summon[MainOpen[4, (-4)] =:= 8]
