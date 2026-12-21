package arfatect.mut.onh.M0_pure

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0009_OpenNoHole:
  type LibV1[U <: Int] = (SafeDiv[((U + 3) * 5), 2] - 7)
  type PrepRec[K <: Int, Acc <: Int] <: Int = (K <= 0) match { case true => Acc; case false => ((SafeMod[Acc, 2] == 0) match { case true => PrepRec[K - 1, (Acc + K) + 6]; case false => PrepRec[K - 1, Acc - 4] }) }
  type Prep[X <: Int] <: Int = Tuple1[PrepRec[19, (X * 3) + 8]] match { case Tuple1[r] => r + SafeDiv[r, 2] }
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > 12) match { case true => (((M * 3) + (Y * 1)) + 8); case false => (((M * 2) - SafeMod[Y, 2]) + 2) }
  type MainOpen[X <: Int, Y <: Int] = Post[LibV1[Prep[X]], Y]
  val check0 = summon[MainOpen[10, (-8)] =:= (-62)]
  val check1 = summon[MainOpen[10, (-5)] =:= (-61)]
  val check2 = summon[MainOpen[10, 15] =:= (-63)]
