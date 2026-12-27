package arfatect.mut.onh.M0_pure

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0020_OpenNoHole:
  type LibV1[U <: Int] <: Int = (U < (-3)) match { case true => (U + 2); case false => ((U < 2) match { case true => ((U * 2) - 4); case false => (SafeDiv[U, 2] + 4) }) }
  type PrepRec[K <: Int, Acc <: Int] <: Int = (K <= 0) match { case true => Acc; case false => ((SafeMod[Acc, 2] == 0) match { case true => PrepRec[K - 1, (Acc + K) + 1]; case false => PrepRec[K - 1, Acc - 1] }) }
  type Prep[X <: Int] <: Int = Tuple1[PrepRec[17, (X * 2) + 0]] match { case Tuple1[r] => r + SafeDiv[r, 2] }
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > (-8)) match { case true => (((M * (-1)) + (Y * (-2))) + 7); case false => (((M * 1) - SafeMod[Y, 3]) + (-2)) }
  type MainOpen[X <: Int, Y <: Int] = Post[LibV1[Prep[X]], Y]
  val check0 = summon[MainOpen[8, (-6)] =:= (-64)]
  val check1 = summon[MainOpen[8, 7] =:= (-90)]
  val check2 = summon[MainOpen[8, 9] =:= (-94)]
