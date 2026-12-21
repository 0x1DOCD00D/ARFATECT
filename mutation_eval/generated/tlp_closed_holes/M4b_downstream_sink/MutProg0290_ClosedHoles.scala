package arfatect.mut.ch.M4b_downstream_sink

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0290_ClosedHoles:
  type LibV1[U <: Int] <: Int = (U < 6) match { case true => (U + 3); case false => ((U < 22) match { case true => ((U * 2) - 2); case false => (SafeDiv[U, 4] + 11) }) }
  type PrepRec[K <: Int, Acc <: Int] <: Int = (K <= 0) match { case true => Acc; case false => ((SafeMod[Acc, 2] == 0) match { case true => PrepRec[K - 1, (Acc + K) + 3]; case false => PrepRec[K - 1, Acc - 5] }) }
  type Prep[X <: Int] <: Int = Tuple1[PrepRec[21, (X * 2) + 1]] match { case Tuple1[r] => r + SafeDiv[r, 3] }
  type DownModel[M <: Int, Y <: Int] <: Int = (M, Y) match { case (47, 8) => 796; case (47, 11) => 888; case (47, 13) => 768 }
  type MainOpenH[Lib[_ <: Int] <: Int, Down[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = Down[Lib[Prep[X]], Y]
  type MainClosedH = MainOpenH[LibV1, DownModel, 12, 8]
  val check0 = summon[MainClosedH =:= 796]
