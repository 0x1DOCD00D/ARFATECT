package arfatect.mut.onh.M0_pure

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0025_OpenNoHole:
  type LibV1[U <: Int] <: Int = (U < 6) match { case true => (U + 10); case false => ((U < 19) match { case true => ((U * 3) - 1); case false => (SafeDiv[U, 3] + 5) }) }
  type PrepRec[K <: Int, Acc <: Int] <: Int = (K <= 0) match { case true => Acc; case false => ((SafeMod[Acc, 3] == 0) match { case true => PrepRec[K - 1, (Acc + K) + 2]; case false => PrepRec[K - 1, Acc - 4] }) }
  type Prep[X <: Int] <: Int = Tuple1[PrepRec[18, (X * 1) + 2]] match { case Tuple1[r] => r + SafeDiv[r, 3] }
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > 0) match { case true => (((M * 3) + (Y * 2)) + 8); case false => (((M * 1) - SafeMod[Y, 3]) + (-4)) }
  type MainOpen[X <: Int, Y <: Int] = Post[LibV1[Prep[X]], Y]
  val check0 = summon[MainOpen[5, (-7)] =:= 51]
  val check1 = summon[MainOpen[5, 6] =:= 77]
  val check2 = summon[MainOpen[5, 13] =:= 91]
