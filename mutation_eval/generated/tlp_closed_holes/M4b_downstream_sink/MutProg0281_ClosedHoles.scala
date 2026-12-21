package arfatect.mut.ch.M4b_downstream_sink

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0281_ClosedHoles:
  type LibV1[U <: Int] <: Int = (U < 6) match { case true => (U + 9); case false => ((U < 12) match { case true => ((U * 3) - 2); case false => (SafeDiv[U, 3] + 14) }) }
  type PrepRec[K <: Int, Acc <: Int] <: Int = (K <= 0) match { case true => Acc; case false => ((SafeMod[Acc, 2] == 0) match { case true => PrepRec[K - 1, (Acc + K) + 6]; case false => PrepRec[K - 1, Acc - 2] }) }
  type Prep[X <: Int] <: Int = Tuple1[PrepRec[14, (X * 3) + 2]] match { case Tuple1[r] => r + SafeDiv[r, 3] }
  type DownModel[M <: Int, Y <: Int] <: Int = (M, Y) match { case ((-21), (-8)) => 49; case ((-21), (-1)) => 166; case ((-21), 2) => 211 }
  type MainOpenH[Lib[_ <: Int] <: Int, Down[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = Down[Lib[Prep[X]], Y]
  type MainClosedH = MainOpenH[LibV1, DownModel, 1, (-8)]
  val check0 = summon[MainClosedH =:= 49]
