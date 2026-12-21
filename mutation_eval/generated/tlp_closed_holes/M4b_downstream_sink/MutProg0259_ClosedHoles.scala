package arfatect.mut.ch.M4b_downstream_sink

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0259_ClosedHoles:
  type LibV1[U <: Int] <: Int = (U < 5) match { case true => (U + 9); case false => ((U < 14) match { case true => ((U * 3) - 1); case false => (SafeDiv[U, 4] + 14) }) }
  type PrepRec[K <: Int, Acc <: Int] <: Int = (K <= 0) match { case true => Acc; case false => ((SafeMod[Acc, 2] == 0) match { case true => PrepRec[K - 1, (Acc + K) + 4]; case false => PrepRec[K - 1, Acc - 3] }) }
  type Prep[X <: Int] <: Int = Tuple1[PrepRec[20, (X * 1) + 5]] match { case Tuple1[r] => r + SafeDiv[r, 2] }
  type DownModel[M <: Int, Y <: Int] <: Int = (M, Y) match { case (68, (-5)) => 1511; case (68, (-4)) => 1575; case (68, 12) => 1223 }
  type MainOpenH[Lib[_ <: Int] <: Int, Down[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = Down[Lib[Prep[X]], Y]
  type MainClosedH = MainOpenH[LibV1, DownModel, 3, (-5)]
  val check0 = summon[MainClosedH =:= 1511]
