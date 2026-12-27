package arfatect.mut.onh.M0_pure

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0042_OpenNoHole:
  type LibV1[U <: Int] = (SafeDiv[((U + 5) * 4), 2] - (-1))
  type PrepRec[K <: Int, Acc <: Int] <: Int = (K <= 0) match { case true => Acc; case false => ((SafeMod[Acc, 2] == 0) match { case true => PrepRec[K - 1, (Acc + K) + 4]; case false => PrepRec[K - 1, Acc - 1] }) }
  type Prep[X <: Int] <: Int = Tuple1[PrepRec[18, (X * 3) + 3]] match { case Tuple1[r] => r + SafeDiv[r, 2] }
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > 14) match { case true => (((M * 2) + (Y * (-2))) + 7); case false => (((M * 2) - SafeMod[Y, 3]) + 1) }
  type MainOpen[X <: Int, Y <: Int] = Post[LibV1[Prep[X]], Y]
  val check0 = summon[MainOpen[4, (-8)] =:= 781]
  val check1 = summon[MainOpen[4, (-6)] =:= 777]
  val check2 = summon[MainOpen[4, 2] =:= 761]
