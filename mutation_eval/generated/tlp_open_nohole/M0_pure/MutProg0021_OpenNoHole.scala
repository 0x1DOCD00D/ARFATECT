package arfatect.mut.onh.M0_pure

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0021_OpenNoHole:
  type LibV1[U <: Int] = ((SafeMod[((U * 5) + 3), 11] * 2) + 8)
  type PrepRec[K <: Int, Acc <: Int] <: Int = (K <= 0) match { case true => Acc; case false => ((SafeMod[Acc, 2] == 0) match { case true => PrepRec[K - 1, (Acc + K) + 1]; case false => PrepRec[K - 1, Acc - 1] }) }
  type Prep[X <: Int] <: Int = Tuple1[PrepRec[22, (X * 1) + 4]] match { case Tuple1[r] => r + SafeDiv[r, 2] }
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > (-9)) match { case true => (((M * 2) + (Y * 2)) + (-5)); case false => (((M * 1) - SafeMod[Y, 2]) + 4) }
  type MainOpen[X <: Int, Y <: Int] = Post[LibV1[Prep[X]], Y]
  val check0 = summon[MainOpen[4, (-7)] =:= 29]
  val check1 = summon[MainOpen[4, (-4)] =:= 35]
  val check2 = summon[MainOpen[4, 7] =:= 57]
