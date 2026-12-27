package arfatect.mut.ch.M4b_downstream_sink

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0272_ClosedHoles:
  type LibV1[U <: Int] <: Int = (U > 8) match { case true => ((U * (-2)) - 5); case false => ((U * 2) + 8) }
  type PrepRec[K <: Int, Acc <: Int] <: Int = (K <= 0) match { case true => Acc; case false => ((SafeMod[Acc, 3] == 0) match { case true => PrepRec[K - 1, (Acc + K) + 1]; case false => PrepRec[K - 1, Acc - 2] }) }
  type Prep[X <: Int] <: Int = Tuple1[PrepRec[28, (X * 2) + (-2)]] match { case Tuple1[r] => r + SafeDiv[r, 3] }
  type DownModel[M <: Int, Y <: Int] <: Int = (M, Y) match { case ((-689), 7) => (-4787); case ((-689), 10) => (-4795); case ((-689), 12) => (-4555) }
  type MainOpenH[Lib[_ <: Int] <: Int, Down[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = Down[Lib[Prep[X]], Y]
  type MainClosedH = MainOpenH[LibV1, DownModel, 9, 7]
  val check0 = summon[MainClosedH =:= (-4787)]
