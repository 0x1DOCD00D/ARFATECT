package arfatect.mut.onh.M0_pure

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0018_OpenNoHole:
  type LibV1[U <: Int] <: Int = (U < (-3)) match { case true => (U + 10); case false => ((U < 2) match { case true => ((U * 2) - 9); case false => (SafeDiv[U, 4] + 8) }) }
  type PrepRec[K <: Int, Acc <: Int] <: Int = (K <= 0) match { case true => Acc; case false => ((SafeMod[Acc, 2] == 0) match { case true => PrepRec[K - 1, (Acc + K) + 3]; case false => PrepRec[K - 1, Acc - 2] }) }
  type Prep[X <: Int] <: Int = Tuple1[PrepRec[14, (X * 2) + 8]] match { case Tuple1[r] => r + SafeDiv[r, 2] }
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > 8) match { case true => (((M * 2) + (Y * 2)) + 7); case false => (((M * 2) - SafeMod[Y, 2]) + (-4)) }
  type MainOpen[X <: Int, Y <: Int] = Post[LibV1[Prep[X]], Y]
  val check0 = summon[MainOpen[4, 4] =:= 35]
  val check1 = summon[MainOpen[4, 7] =:= 41]
  val check2 = summon[MainOpen[4, 13] =:= 53]
