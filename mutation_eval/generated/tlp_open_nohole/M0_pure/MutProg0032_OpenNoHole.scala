package arfatect.mut.onh.M0_pure

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0032_OpenNoHole:
  type LibV1[U <: Int] <: Int = (U > 2) match { case true => ((U * (-2)) - 5); case false => ((U * 1) + 4) }
  type PrepRec[K <: Int, Acc <: Int] <: Int = (K <= 0) match { case true => Acc; case false => ((SafeMod[Acc, 3] == 0) match { case true => PrepRec[K - 1, (Acc + K) + 2]; case false => PrepRec[K - 1, Acc - 1] }) }
  type Prep[X <: Int] <: Int = Tuple1[PrepRec[19, (X * 1) + 2]] match { case Tuple1[r] => r + SafeDiv[r, 2] }
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > 4) match { case true => (((M * 3) + (Y * (-2))) + 6); case false => (((M * 2) - SafeMod[Y, 3]) + 6) }
  type MainOpen[X <: Int, Y <: Int] = Post[LibV1[Prep[X]], Y]
  val check0 = summon[MainOpen[6, (-8)] =:= (-414)]
  val check1 = summon[MainOpen[6, (-4)] =:= (-415)]
  val check2 = summon[MainOpen[6, 13] =:= (-417)]
