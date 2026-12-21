package arfatect.mut.onh.M0_pure

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0045_OpenNoHole:
  type LibV1[U <: Int] = (SafeDiv[((U + 7) * 5), 3] - 7)
  type PrepRec[K <: Int, Acc <: Int] <: Int = (K <= 0) match { case true => Acc; case false => ((SafeMod[Acc, 3] == 0) match { case true => PrepRec[K - 1, (Acc + K) + 1]; case false => PrepRec[K - 1, Acc - 4] }) }
  type Prep[X <: Int] <: Int = Tuple1[PrepRec[28, (X * 1) + 5]] match { case Tuple1[r] => r + SafeDiv[r, 3] }
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > (-8)) match { case true => (((M * 2) + (Y * (-2))) + (-4)); case false => (((M * 1) - SafeMod[Y, 2]) + (-2)) }
  type MainOpen[X <: Int, Y <: Int] = Post[LibV1[Prep[X]], Y]
  val check0 = summon[MainOpen[6, 7] =:= 398]
  val check1 = summon[MainOpen[6, 12] =:= 388]
  val check2 = summon[MainOpen[6, 14] =:= 384]
