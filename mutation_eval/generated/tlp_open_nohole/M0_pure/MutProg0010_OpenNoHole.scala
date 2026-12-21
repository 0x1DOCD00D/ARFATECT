package arfatect.mut.onh.M0_pure

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0010_OpenNoHole:
  type LibV1[U <: Int] <: Int = (U < (-3)) match { case true => (U + 7); case false => ((U < 7) match { case true => ((U * 3) - 3); case false => (SafeDiv[U, 4] + 8) }) }
  type PrepRec[K <: Int, Acc <: Int] <: Int = (K <= 0) match { case true => Acc; case false => ((SafeMod[Acc, 3] == 0) match { case true => PrepRec[K - 1, (Acc + K) + 5]; case false => PrepRec[K - 1, Acc - 2] }) }
  type Prep[X <: Int] <: Int = Tuple1[PrepRec[19, (X * 2) + (-2)]] match { case Tuple1[r] => r + SafeDiv[r, 2] }
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > 8) match { case true => (((M * 2) + (Y * (-2))) + 9); case false => (((M * 2) - SafeMod[Y, 2]) + 8) }
  type MainOpen[X <: Int, Y <: Int] = Post[LibV1[Prep[X]], Y]
  val check0 = summon[MainOpen[11, (-4)] =:= 167]
  val check1 = summon[MainOpen[11, 7] =:= 145]
  val check2 = summon[MainOpen[11, 12] =:= 135]
