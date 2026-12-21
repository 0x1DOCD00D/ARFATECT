package arfatect.mut.cnh.M0_pure

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0022_ClosedNoHole:
  type LibV1[U <: Int] <: Int = (U < (-2)) match { case true => (U + 8); case false => ((U < 3) match { case true => ((U * 2) - 2); case false => (SafeDiv[U, 4] + 9) }) }
  type PrepRec[K <: Int, Acc <: Int] <: Int = (K <= 0) match { case true => Acc; case false => ((SafeMod[Acc, 3] == 0) match { case true => PrepRec[K - 1, (Acc + K) + 5]; case false => PrepRec[K - 1, Acc - 5] }) }
  type Prep[X <: Int] <: Int = Tuple1[PrepRec[16, (X * 3) + (-3)]] match { case Tuple1[r] => r + SafeDiv[r, 3] }
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > 15) match { case true => (((M * (-1)) + (Y * (-2))) + (-7)); case false => (((M * 2) - SafeMod[Y, 5]) + (-3)) }
  type MainOpen[X <: Int, Y <: Int] = Post[LibV1[Prep[X]], Y]
  type MainClosed = MainOpen[8, (-6)]
  val check0 = summon[MainClosed =:= (-53)]
