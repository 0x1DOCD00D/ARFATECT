package arfatect.mut.ch.M0_pure

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0040_ClosedHoles:
  type LibV1[U <: Int] <: Int = (U > 11) match { case true => ((U * (-2)) - 10); case false => ((U * 3) + 1) }
  type PrepRec[K <: Int, Acc <: Int] <: Int = (K <= 0) match { case true => Acc; case false => ((SafeMod[Acc, 3] == 0) match { case true => PrepRec[K - 1, (Acc + K) + 4]; case false => PrepRec[K - 1, Acc - 4] }) }
  type Prep[X <: Int] <: Int = Tuple1[PrepRec[16, (X * 1) + 3]] match { case Tuple1[r] => r + SafeDiv[r, 2] }
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > 8) match { case true => (((M * 2) + (Y * (-2))) + 6); case false => (((M * 1) - SafeMod[Y, 3]) + (-3)) }
  type MainOpenH[Lib[_ <: Int] <: Int, X <: Int, Y <: Int] = Post[Lib[Prep[X]], Y]
  type MainClosedH = MainOpenH[LibV1, 10, (-4)]
  val check0 = summon[MainClosedH =:= (-152)]
