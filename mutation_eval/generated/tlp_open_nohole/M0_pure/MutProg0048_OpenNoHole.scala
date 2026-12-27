package arfatect.mut.onh.M0_pure

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0048_OpenNoHole:
  type LibV1[U <: Int] <: Int = (U < (-4)) match { case true => (U + 9); case false => ((U < 7) match { case true => ((U * 3) - 5); case false => (SafeDiv[U, 2] + 8) }) }
  type PrepRec[K <: Int, Acc <: Int] <: Int = (K <= 0) match { case true => Acc; case false => ((SafeMod[Acc, 3] == 0) match { case true => PrepRec[K - 1, (Acc + K) + 5]; case false => PrepRec[K - 1, Acc - 4] }) }
  type Prep[X <: Int] <: Int = Tuple1[PrepRec[18, (X * 1) + 4]] match { case Tuple1[r] => r + SafeDiv[r, 2] }
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > 11) match { case true => (((M * 3) + (Y * 1)) + 3); case false => (((M * 1) - SafeMod[Y, 2]) + (-2)) }
  type MainOpen[X <: Int, Y <: Int] = Post[LibV1[Prep[X]], Y]
  val check0 = summon[MainOpen[10, (-6)] =:= 147]
  val check1 = summon[MainOpen[10, (-2)] =:= 151]
  val check2 = summon[MainOpen[10, 2] =:= 155]
