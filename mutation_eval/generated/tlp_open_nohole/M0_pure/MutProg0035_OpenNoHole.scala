package arfatect.mut.onh.M0_pure

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0035_OpenNoHole:
  type LibV1[U <: Int] <: Int = (U > 25) match { case true => ((U * (-2)) - 4); case false => ((U * 1) + 10) }
  type PrepRec[K <: Int, Acc <: Int] <: Int = (K <= 0) match { case true => Acc; case false => ((SafeMod[Acc, 3] == 0) match { case true => PrepRec[K - 1, (Acc + K) + 1]; case false => PrepRec[K - 1, Acc - 4] }) }
  type Prep[X <: Int] <: Int = Tuple1[PrepRec[24, (X * 2) + (-1)]] match { case Tuple1[r] => r + SafeDiv[r, 2] }
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > 4) match { case true => (((M * (-1)) + (Y * (-2))) + 5); case false => (((M * 2) - SafeMod[Y, 5]) + (-5)) }
  type MainOpen[X <: Int, Y <: Int] = Post[LibV1[Prep[X]], Y]
  val check0 = summon[MainOpen[8, (-7)] =:= (-491)]
  val check1 = summon[MainOpen[8, (-2)] =:= (-491)]
  val check2 = summon[MainOpen[8, 0] =:= (-493)]
