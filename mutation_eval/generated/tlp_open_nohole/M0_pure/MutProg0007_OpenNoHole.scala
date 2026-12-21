package arfatect.mut.onh.M0_pure

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0007_OpenNoHole:
  type LibV1[U <: Int] <: Int = (U > 18) match { case true => ((U * 2) - 5); case false => ((U * 2) + 12) }
  type PrepRec[K <: Int, Acc <: Int] <: Int = (K <= 0) match { case true => Acc; case false => ((SafeMod[Acc, 2] == 0) match { case true => PrepRec[K - 1, (Acc + K) + 6]; case false => PrepRec[K - 1, Acc - 4] }) }
  type Prep[X <: Int] <: Int = Tuple1[PrepRec[15, (X * 3) + 6]] match { case Tuple1[r] => r + SafeDiv[r, 2] }
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > 8) match { case true => (((M * 2) + (Y * (-2))) + (-5)); case false => (((M * 1) - SafeMod[Y, 5]) + 2) }
  type MainOpen[X <: Int, Y <: Int] = Post[LibV1[Prep[X]], Y]
  val check0 = summon[MainOpen[5, (-8)] =:= (-99)]
  val check1 = summon[MainOpen[5, 2] =:= (-104)]
  val check2 = summon[MainOpen[5, 7] =:= (-104)]
