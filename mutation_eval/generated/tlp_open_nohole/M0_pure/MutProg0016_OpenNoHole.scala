package arfatect.mut.onh.M0_pure

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0016_OpenNoHole:
  type LibV1[U <: Int] <: Int = (U > 16) match { case true => ((U * 2) - 15); case false => ((U * 2) + 8) }
  type PrepRec[K <: Int, Acc <: Int] <: Int = (K <= 0) match { case true => Acc; case false => ((SafeMod[Acc, 2] == 0) match { case true => PrepRec[K - 1, (Acc + K) + 5]; case false => PrepRec[K - 1, Acc - 4] }) }
  type Prep[X <: Int] <: Int = Tuple1[PrepRec[28, (X * 1) + 3]] match { case Tuple1[r] => r + SafeDiv[r, 3] }
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > (-4)) match { case true => (((M * 3) + (Y * (-2))) + (-5)); case false => (((M * 1) - SafeMod[Y, 5]) + 5) }
  type MainOpen[X <: Int, Y <: Int] = Post[LibV1[Prep[X]], Y]
  val check0 = summon[MainOpen[8, (-6)] =:= (-254)]
  val check1 = summon[MainOpen[8, 8] =:= (-258)]
  val check2 = summon[MainOpen[8, 11] =:= (-256)]
