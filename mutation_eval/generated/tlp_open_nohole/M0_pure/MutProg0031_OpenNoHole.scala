package arfatect.mut.onh.M0_pure

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0031_OpenNoHole:
  type LibV1[U <: Int] = ((SafeMod[((U * 2) + 10), 7] * 3) + 10)
  type PrepRec[K <: Int, Acc <: Int] <: Int = (K <= 0) match { case true => Acc; case false => ((SafeMod[Acc, 2] == 0) match { case true => PrepRec[K - 1, (Acc + K) + 4]; case false => PrepRec[K - 1, Acc - 1] }) }
  type Prep[X <: Int] <: Int = Tuple1[PrepRec[23, (X * 2) + 7]] match { case Tuple1[r] => r + SafeDiv[r, 2] }
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > 5) match { case true => (((M * 3) + (Y * (-2))) + (-7)); case false => (((M * 1) - SafeMod[Y, 5]) + (-5)) }
  type MainOpen[X <: Int, Y <: Int] = Post[LibV1[Prep[X]], Y]
  val check0 = summon[MainOpen[7, (-6)] =:= 62]
  val check1 = summon[MainOpen[7, (-4)] =:= 58]
  val check2 = summon[MainOpen[7, 4] =:= 42]
