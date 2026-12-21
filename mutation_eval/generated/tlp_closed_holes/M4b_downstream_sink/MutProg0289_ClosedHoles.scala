package arfatect.mut.ch.M4b_downstream_sink

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0289_ClosedHoles:
  type LibV1[U <: Int] = ((SafeMod[((U * 2) + 11), 9] * 2) + 2)
  type PrepRec[K <: Int, Acc <: Int] <: Int = (K <= 0) match { case true => Acc; case false => ((SafeMod[Acc, 3] == 0) match { case true => PrepRec[K - 1, (Acc + K) + 3]; case false => PrepRec[K - 1, Acc - 4] }) }
  type Prep[X <: Int] <: Int = Tuple1[PrepRec[13, (X * 1) + (-3)]] match { case Tuple1[r] => r + SafeDiv[r, 2] }
  type DownModel[M <: Int, Y <: Int] <: Int = (M, Y) match { case (12, (-3)) => 306; case (12, (-2)) => 306; case (12, 14) => 146 }
  type MainOpenH[Lib[_ <: Int] <: Int, Down[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = Down[Lib[Prep[X]], Y]
  type MainClosedH = MainOpenH[LibV1, DownModel, 9, (-3)]
  val check0 = summon[MainClosedH =:= 306]
