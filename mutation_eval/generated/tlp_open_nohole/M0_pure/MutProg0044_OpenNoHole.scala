package arfatect.mut.onh.M0_pure

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0044_OpenNoHole:
  type LibV1[U <: Int] = ((SafeMod[((U * 2) + 11), 7] * 4) + 5)
  type PrepRec[K <: Int, Acc <: Int] <: Int = (K <= 0) match { case true => Acc; case false => ((SafeMod[Acc, 2] == 0) match { case true => PrepRec[K - 1, (Acc + K) + 2]; case false => PrepRec[K - 1, Acc - 2] }) }
  type Prep[X <: Int] <: Int = Tuple1[PrepRec[20, (X * 1) + 6]] match { case Tuple1[r] => r + SafeDiv[r, 2] }
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > (-4)) match { case true => (((M * (-1)) + (Y * (-2))) + 0); case false => (((M * 1) - SafeMod[Y, 5]) + 3) }
  type MainOpen[X <: Int, Y <: Int] = Post[LibV1[Prep[X]], Y]
  val check0 = summon[MainOpen[4, (-1)] =:= (-23)]
  val check1 = summon[MainOpen[4, 6] =:= (-37)]
  val check2 = summon[MainOpen[4, 13] =:= (-51)]
