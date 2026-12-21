package arfatect.mut.ch.M0_pure

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0000_ClosedHoles:
  type LibV1[U <: Int] <: Int = (U < 2) match { case true => (U + 6); case false => ((U < 15) match { case true => ((U * 2) - 6); case false => (SafeDiv[U, 4] + 3) }) }
  type PrepRec[K <: Int, Acc <: Int] <: Int = (K <= 0) match { case true => Acc; case false => ((SafeMod[Acc, 2] == 0) match { case true => PrepRec[K - 1, (Acc + K) + 2]; case false => PrepRec[K - 1, Acc - 4] }) }
  type Prep[X <: Int] <: Int = Tuple1[PrepRec[12, (X * 3) + 0]] match { case Tuple1[r] => r + SafeDiv[r, 3] }
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > (-3)) match { case true => (((M * 2) + (Y * 2)) + (-5)); case false => (((M * 1) - SafeMod[Y, 2]) + 2) }
  type MainOpenH[Lib[_ <: Int] <: Int, X <: Int, Y <: Int] = Post[Lib[Prep[X]], Y]
  type MainClosedH = MainOpenH[LibV1, 10, (-6)]
  val check0 = summon[MainClosedH =:= (-1)]
