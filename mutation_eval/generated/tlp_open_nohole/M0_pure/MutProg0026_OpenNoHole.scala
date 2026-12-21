package arfatect.mut.onh.M0_pure

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0026_OpenNoHole:
  type LibV1[U <: Int] <: Int = (U > (-4)) match { case true => ((U * 2) - 7); case false => ((U * 1) + 9) }
  type PrepRec[K <: Int, Acc <: Int] <: Int = (K <= 0) match { case true => Acc; case false => ((SafeMod[Acc, 2] == 0) match { case true => PrepRec[K - 1, (Acc + K) + 5]; case false => PrepRec[K - 1, Acc - 2] }) }
  type Prep[X <: Int] <: Int = Tuple1[PrepRec[22, (X * 3) + (-1)]] match { case Tuple1[r] => r + SafeDiv[r, 3] }
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > 19) match { case true => (((M * (-1)) + (Y * (-2))) + 4); case false => (((M * 2) - SafeMod[Y, 5]) + 3) }
  type MainOpen[X <: Int, Y <: Int] = Post[LibV1[Prep[X]], Y]
  val check0 = summon[MainOpen[6, 3] =:= (-54)]
  val check1 = summon[MainOpen[6, 5] =:= (-51)]
  val check2 = summon[MainOpen[6, 11] =:= (-52)]
