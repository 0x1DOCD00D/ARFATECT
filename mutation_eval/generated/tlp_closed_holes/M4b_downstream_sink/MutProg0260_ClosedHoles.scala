package arfatect.mut.ch.M4b_downstream_sink

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0260_ClosedHoles:
  type LibV1[U <: Int] <: Int = (U > 0) match { case true => ((U * 3) - 4); case false => ((U * 1) + 1) }
  type PrepRec[K <: Int, Acc <: Int] <: Int = (K <= 0) match { case true => Acc; case false => ((SafeMod[Acc, 2] == 0) match { case true => PrepRec[K - 1, (Acc + K) + 3]; case false => PrepRec[K - 1, Acc - 2] }) }
  type Prep[X <: Int] <: Int = Tuple1[PrepRec[27, (X * 2) + 2]] match { case Tuple1[r] => r + SafeDiv[r, 3] }
  type DownModel[M <: Int, Y <: Int] <: Int = (M, Y) match { case (104, 0) => 5636; case (104, 13) => 5108; case (104, 15) => 5092 }
  type MainOpenH[Lib[_ <: Int] <: Int, Down[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = Down[Lib[Prep[X]], Y]
  type MainClosedH = MainOpenH[LibV1, DownModel, 8, 0]
  val check0 = summon[MainClosedH =:= 5636]
