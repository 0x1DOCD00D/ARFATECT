package arfatect.mut.onh.M0_pure

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0004_OpenNoHole:
  type LibV1[U <: Int] <: Int = (U > 24) match { case true => ((U * 2) - 8); case false => ((U * 3) + 3) }
  type PrepRec[K <: Int, Acc <: Int] <: Int = (K <= 0) match { case true => Acc; case false => ((SafeMod[Acc, 2] == 0) match { case true => PrepRec[K - 1, (Acc + K) + 2]; case false => PrepRec[K - 1, Acc - 2] }) }
  type Prep[X <: Int] <: Int = Tuple1[PrepRec[14, (X * 1) + 1]] match { case Tuple1[r] => r + SafeDiv[r, 3] }
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > (-9)) match { case true => (((M * (-1)) + (Y * 1)) + (-1)); case false => (((M * 2) - SafeMod[Y, 3]) + 5) }
  type MainOpen[X <: Int, Y <: Int] = Post[LibV1[Prep[X]], Y]
  val check0 = summon[MainOpen[5, 6] =:= (-49)]
  val check1 = summon[MainOpen[5, 7] =:= (-48)]
  val check2 = summon[MainOpen[5, 9] =:= (-46)]
