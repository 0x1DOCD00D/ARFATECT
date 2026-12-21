package arfatect.mut.onh.M0_pure

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0013_OpenNoHole:
  type LibV1[U <: Int] = (SafeDiv[((U + 8) * 5), 2] - 8)
  type PrepRec[K <: Int, Acc <: Int] <: Int = (K <= 0) match { case true => Acc; case false => ((SafeMod[Acc, 3] == 0) match { case true => PrepRec[K - 1, (Acc + K) + 2]; case false => PrepRec[K - 1, Acc - 3] }) }
  type Prep[X <: Int] <: Int = Tuple1[PrepRec[13, (X * 3) + 1]] match { case Tuple1[r] => r + SafeDiv[r, 3] }
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > (-7)) match { case true => (((M * (-1)) + (Y * (-2))) + 1); case false => (((M * 2) - SafeMod[Y, 3]) + (-2)) }
  type MainOpen[X <: Int, Y <: Int] = Post[LibV1[Prep[X]], Y]
  val check0 = summon[MainOpen[11, 7] =:= (-10)]
  val check1 = summon[MainOpen[11, 9] =:= (-14)]
  val check2 = summon[MainOpen[11, 15] =:= (-26)]
