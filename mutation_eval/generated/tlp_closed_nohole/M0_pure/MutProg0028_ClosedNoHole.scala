package arfatect.mut.cnh.M0_pure

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0028_ClosedNoHole:
  type LibV1[U <: Int] <: Int = (U > 24) match { case true => ((U * (-2)) - 10); case false => ((U * 3) + 9) }
  type PrepRec[K <: Int, Acc <: Int] <: Int = (K <= 0) match { case true => Acc; case false => ((SafeMod[Acc, 2] == 0) match { case true => PrepRec[K - 1, (Acc + K) + 4]; case false => PrepRec[K - 1, Acc - 4] }) }
  type Prep[X <: Int] <: Int = Tuple1[PrepRec[28, (X * 3) + 1]] match { case Tuple1[r] => r + SafeDiv[r, 3] }
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > (-6)) match { case true => (((M * (-1)) + (Y * 2)) + 3); case false => (((M * 2) - SafeMod[Y, 2]) + (-3)) }
  type MainOpen[X <: Int, Y <: Int] = Post[LibV1[Prep[X]], Y]
  type MainClosed = MainOpen[1, (-2)]
  val check0 = summon[MainClosed =:= (-279)]
