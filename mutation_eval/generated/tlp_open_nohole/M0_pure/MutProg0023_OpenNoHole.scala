package arfatect.mut.onh.M0_pure

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0023_OpenNoHole:
  type LibV1[U <: Int] = (SafeDiv[((U + 14) * 3), 2] - 9)
  type PrepRec[K <: Int, Acc <: Int] <: Int = (K <= 0) match { case true => Acc; case false => ((SafeMod[Acc, 3] == 0) match { case true => PrepRec[K - 1, (Acc + K) + 3]; case false => PrepRec[K - 1, Acc - 4] }) }
  type Prep[X <: Int] <: Int = Tuple1[PrepRec[20, (X * 3) + 3]] match { case Tuple1[r] => r + SafeDiv[r, 2] }
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > 10) match { case true => (((M * 2) + (Y * 2)) + 1); case false => (((M * 2) - SafeMod[Y, 2]) + 3) }
  type MainOpen[X <: Int, Y <: Int] = Post[LibV1[Prep[X]], Y]
  val check0 = summon[MainOpen[5, 3] =:= 319]
  val check1 = summon[MainOpen[5, 8] =:= 329]
  val check2 = summon[MainOpen[5, 12] =:= 337]
