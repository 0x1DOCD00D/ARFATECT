package arfatect.mut.onh.M0_pure

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0012_OpenNoHole:
  type LibV1[U <: Int] <: Int = (U > 18) match { case true => ((U * (-2)) - 3); case false => ((U * 2) + 6) }
  type PrepRec[K <: Int, Acc <: Int] <: Int = (K <= 0) match { case true => Acc; case false => ((SafeMod[Acc, 2] == 0) match { case true => PrepRec[K - 1, (Acc + K) + 3]; case false => PrepRec[K - 1, Acc - 2] }) }
  type Prep[X <: Int] <: Int = Tuple1[PrepRec[20, (X * 1) + 2]] match { case Tuple1[r] => r + SafeDiv[r, 3] }
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > 17) match { case true => (((M * (-1)) + (Y * 2)) + (-2)); case false => (((M * 1) - SafeMod[Y, 2]) + (-3)) }
  type MainOpen[X <: Int, Y <: Int] = Post[LibV1[Prep[X]], Y]
  val check0 = summon[MainOpen[2, (-1)] =:= (-24)]
  val check1 = summon[MainOpen[2, 2] =:= (-25)]
  val check2 = summon[MainOpen[2, 14] =:= (-25)]
