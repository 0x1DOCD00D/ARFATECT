package arfatect.mut.onh.M0_pure

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0047_OpenNoHole:
  type LibV1[U <: Int] = (SafeDiv[((U + 6) * 3), 2] - 2)
  type PrepRec[K <: Int, Acc <: Int] <: Int = (K <= 0) match { case true => Acc; case false => ((SafeMod[Acc, 3] == 0) match { case true => PrepRec[K - 1, (Acc + K) + 5]; case false => PrepRec[K - 1, Acc - 1] }) }
  type Prep[X <: Int] <: Int = Tuple1[PrepRec[27, (X * 2) + 8]] match { case Tuple1[r] => r + SafeDiv[r, 2] }
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > (-4)) match { case true => (((M * (-1)) + (Y * 1)) + (-1)); case false => (((M * 2) - SafeMod[Y, 5]) + 5) }
  type MainOpen[X <: Int, Y <: Int] = Post[LibV1[Prep[X]], Y]
  val check0 = summon[MainOpen[10, 0] =:= (-432)]
  val check1 = summon[MainOpen[10, 3] =:= (-429)]
  val check2 = summon[MainOpen[10, 12] =:= (-420)]
