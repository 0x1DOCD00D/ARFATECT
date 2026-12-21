package arfatect.mut.ch.M4b_downstream_sink

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0265_ClosedHoles:
  type LibV1[U <: Int] = (SafeDiv[((U + 14) * 3), 2] - (-5))
  type PrepRec[K <: Int, Acc <: Int] <: Int = (K <= 0) match { case true => Acc; case false => ((SafeMod[Acc, 3] == 0) match { case true => PrepRec[K - 1, (Acc + K) + 4]; case false => PrepRec[K - 1, Acc - 5] }) }
  type Prep[X <: Int] <: Int = Tuple1[PrepRec[17, (X * 3) + 4]] match { case Tuple1[r] => r + SafeDiv[r, 3] }
  type DownModel[M <: Int, Y <: Int] <: Int = (M, Y) match { case (92, (-5)) => 7288; case (92, 6) => 6423; case (92, 7) => 6612 }
  type MainOpenH[Lib[_ <: Int] <: Int, Down[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = Down[Lib[Prep[X]], Y]
  type MainClosedH = MainOpenH[LibV1, DownModel, 8, (-5)]
  val check0 = summon[MainClosedH =:= 7288]
