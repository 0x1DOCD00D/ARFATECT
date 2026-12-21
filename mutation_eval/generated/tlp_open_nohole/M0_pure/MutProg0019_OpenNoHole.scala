package arfatect.mut.onh.M0_pure

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0019_OpenNoHole:
  type LibV1[U <: Int] = ((SafeMod[((U * 2) + 5), 7] * 4) + (-4))
  type PrepRec[K <: Int, Acc <: Int] <: Int = (K <= 0) match { case true => Acc; case false => ((SafeMod[Acc, 3] == 0) match { case true => PrepRec[K - 1, (Acc + K) + 6]; case false => PrepRec[K - 1, Acc - 2] }) }
  type Prep[X <: Int] <: Int = Tuple1[PrepRec[28, (X * 1) + 0]] match { case Tuple1[r] => r + SafeDiv[r, 3] }
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > (-5)) match { case true => (((M * 2) + (Y * (-2))) + 7); case false => (((M * 1) - SafeMod[Y, 2]) + (-1)) }
  type MainOpen[X <: Int, Y <: Int] = Post[LibV1[Prep[X]], Y]
  val check0 = summon[MainOpen[12, 5] =:= 21]
  val check1 = summon[MainOpen[12, 8] =:= 15]
  val check2 = summon[MainOpen[12, 10] =:= 11]
