package arfatect.mut.ch.M4b_downstream_sink

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0264_ClosedHoles:
  type LibV1[U <: Int] <: Int = (U < (-4)) match { case true => (U + 3); case false => ((U < 10) match { case true => ((U * 2) - 3); case false => (SafeDiv[U, 3] + 13) }) }
  type PrepRec[K <: Int, Acc <: Int] <: Int = (K <= 0) match { case true => Acc; case false => ((SafeMod[Acc, 3] == 0) match { case true => PrepRec[K - 1, (Acc + K) + 1]; case false => PrepRec[K - 1, Acc - 5] }) }
  type Prep[X <: Int] <: Int = Tuple1[PrepRec[24, (X * 2) + 4]] match { case Tuple1[r] => r + SafeDiv[r, 2] }
  type DownModel[M <: Int, Y <: Int] <: Int = (M, Y) match { case (43, (-7)) => 3490; case (43, (-6)) => 3433; case (43, 13) => 2430 }
  type MainOpenH[Lib[_ <: Int] <: Int, Down[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = Down[Lib[Prep[X]], Y]
  type MainClosedH = MainOpenH[LibV1, DownModel, 10, (-7)]
  val check0 = summon[MainClosedH =:= 3490]
