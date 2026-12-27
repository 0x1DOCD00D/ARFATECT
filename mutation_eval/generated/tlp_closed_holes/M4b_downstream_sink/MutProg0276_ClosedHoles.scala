package arfatect.mut.ch.M4b_downstream_sink

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0276_ClosedHoles:
  type LibV1[U <: Int] = (SafeDiv[((U + 2) * 5), 2] - 4)
  type PrepRec[K <: Int, Acc <: Int] <: Int = (K <= 0) match { case true => Acc; case false => ((SafeMod[Acc, 3] == 0) match { case true => PrepRec[K - 1, (Acc + K) + 5]; case false => PrepRec[K - 1, Acc - 1] }) }
  type Prep[X <: Int] <: Int = Tuple1[PrepRec[18, (X * 1) + (-1)]] match { case Tuple1[r] => r + SafeDiv[r, 2] }
  type DownModel[M <: Int, Y <: Int] <: Int = (M, Y) match { case (303, (-8)) => 9335; case (303, (-7)) => 9668; case (303, 11) => 9250 }
  type MainOpenH[Lib[_ <: Int] <: Int, Down[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = Down[Lib[Prep[X]], Y]
  type MainClosedH = MainOpenH[LibV1, DownModel, 2, (-8)]
  val check0 = summon[MainClosedH =:= 9335]
