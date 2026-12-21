package arfatect.mut.onh.M0_pure

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0043_OpenNoHole:
  type LibV1[U <: Int] <: Int = (U > 5) match { case true => ((U * (-2)) - 8); case false => ((U * 2) + 9) }
  type PrepRec[K <: Int, Acc <: Int] <: Int = (K <= 0) match { case true => Acc; case false => ((SafeMod[Acc, 2] == 0) match { case true => PrepRec[K - 1, (Acc + K) + 6]; case false => PrepRec[K - 1, Acc - 1] }) }
  type Prep[X <: Int] <: Int = Tuple1[PrepRec[21, (X * 2) + 0]] match { case Tuple1[r] => r + SafeDiv[r, 2] }
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > 8) match { case true => (((M * 2) + (Y * (-2))) + 4); case false => (((M * 2) - SafeMod[Y, 5]) + 4) }
  type MainOpen[X <: Int, Y <: Int] = Post[LibV1[Prep[X]], Y]
  val check0 = summon[MainOpen[5, (-8)] =:= (-1129)]
  val check1 = summon[MainOpen[5, 4] =:= (-1136)]
  val check2 = summon[MainOpen[5, 12] =:= (-1134)]
