package arfatect.mut.ch.M0_pure

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0041_ClosedHoles:
  type LibV1[U <: Int] = ((SafeMod[((U * 5) + 6), 9] * 2) + 5)
  type PrepRec[K <: Int, Acc <: Int] <: Int = (K <= 0) match { case true => Acc; case false => ((SafeMod[Acc, 2] == 0) match { case true => PrepRec[K - 1, (Acc + K) + 1]; case false => PrepRec[K - 1, Acc - 3] }) }
  type Prep[X <: Int] <: Int = Tuple1[PrepRec[18, (X * 1) + 1]] match { case Tuple1[r] => r + SafeDiv[r, 2] }
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > (-2)) match { case true => (((M * (-1)) + (Y * 2)) + 3); case false => (((M * 1) - SafeMod[Y, 2]) + (-5)) }
  type MainOpenH[Lib[_ <: Int] <: Int, X <: Int, Y <: Int] = Post[Lib[Prep[X]], Y]
  type MainClosedH = MainOpenH[LibV1, 12, (-8)]
  val check0 = summon[MainClosedH =:= (-30)]
