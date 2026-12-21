package arfatect.mut.onh.M0_pure

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0003_OpenNoHole:
  type LibV1[U <: Int] = (SafeDiv[((U + 3) * 5), 2] - 5)
  type PrepRec[K <: Int, Acc <: Int] <: Int = (K <= 0) match { case true => Acc; case false => ((SafeMod[Acc, 2] == 0) match { case true => PrepRec[K - 1, (Acc + K) + 3]; case false => PrepRec[K - 1, Acc - 3] }) }
  type Prep[X <: Int] <: Int = Tuple1[PrepRec[15, (X * 2) + 3]] match { case Tuple1[r] => r + SafeDiv[r, 3] }
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > 13) match { case true => (((M * 3) + (Y * (-2))) + (-6)); case false => (((M * 2) - SafeMod[Y, 3]) + (-4)) }
  type MainOpen[X <: Int, Y <: Int] = Post[LibV1[Prep[X]], Y]
  val check0 = summon[MainOpen[12, (-8)] =:= 811]
  val check1 = summon[MainOpen[12, (-4)] =:= 803]
  val check2 = summon[MainOpen[12, 3] =:= 789]
