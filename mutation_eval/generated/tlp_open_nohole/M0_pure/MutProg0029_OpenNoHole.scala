package arfatect.mut.onh.M0_pure

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0029_OpenNoHole:
  type LibV1[U <: Int] <: Int = (U < 5) match { case true => (U + 6); case false => ((U < 10) match { case true => ((U * 3) - 9); case false => (SafeDiv[U, 2] + 3) }) }
  type PrepRec[K <: Int, Acc <: Int] <: Int = (K <= 0) match { case true => Acc; case false => ((SafeMod[Acc, 2] == 0) match { case true => PrepRec[K - 1, (Acc + K) + 3]; case false => PrepRec[K - 1, Acc - 2] }) }
  type Prep[X <: Int] <: Int = Tuple1[PrepRec[12, (X * 3) + 1]] match { case Tuple1[r] => r + SafeDiv[r, 3] }
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > (-3)) match { case true => (((M * 3) + (Y * 2)) + (-4)); case false => (((M * 1) - SafeMod[Y, 2]) + 4) }
  type MainOpen[X <: Int, Y <: Int] = Post[LibV1[Prep[X]], Y]
  val check0 = summon[MainOpen[5, (-6)] =:= 11]
  val check1 = summon[MainOpen[5, (-5)] =:= 13]
  val check2 = summon[MainOpen[5, 5] =:= 33]
