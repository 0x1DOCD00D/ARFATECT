package arfatect.mut.ch.M4b_downstream_sink

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0291_ClosedHoles:
  type LibV1[U <: Int] = ((SafeMod[((U * 5) + 7), 5] * 3) + 2)
  type PrepRec[K <: Int, Acc <: Int] <: Int = (K <= 0) match { case true => Acc; case false => ((SafeMod[Acc, 3] == 0) match { case true => PrepRec[K - 1, (Acc + K) + 6]; case false => PrepRec[K - 1, Acc - 3] }) }
  type Prep[X <: Int] <: Int = Tuple1[PrepRec[25, (X * 2) + 2]] match { case Tuple1[r] => r + SafeDiv[r, 2] }
  type DownModel[M <: Int, Y <: Int] <: Int = (M, Y) match { case ((-7), (-8)) => (-63); case ((-7), (-1)) => 10; case ((-7), 0) => 9 }
  type MainOpenH[Lib[_ <: Int] <: Int, Down[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = Down[Lib[Prep[X]], Y]
  type MainClosedH = MainOpenH[LibV1, DownModel, 10, (-8)]
  val check0 = summon[MainClosedH =:= (-63)]
