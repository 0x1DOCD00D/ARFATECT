package arfatect.mut.onh.M0_pure

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0002_OpenNoHole:
  type LibV1[U <: Int] = (SafeDiv[((U + 2) * 3), 3] - (-3))
  type PrepRec[K <: Int, Acc <: Int] <: Int = (K <= 0) match { case true => Acc; case false => ((SafeMod[Acc, 3] == 0) match { case true => PrepRec[K - 1, (Acc + K) + 1]; case false => PrepRec[K - 1, Acc - 5] }) }
  type Prep[X <: Int] <: Int = Tuple1[PrepRec[24, (X * 3) + (-2)]] match { case Tuple1[r] => r + SafeDiv[r, 2] }
  type Post[M <: Int, Y <: Int] <: Int = ((M + Y) > 1) match { case true => (((M * (-1)) + (Y * 1)) + (-6)); case false => (((M * 1) - SafeMod[Y, 2]) + 1) }
  type MainOpen[X <: Int, Y <: Int] = Post[LibV1[Prep[X]], Y]
  val check0 = summon[MainOpen[3, 0] =:= (-230)]
  val check1 = summon[MainOpen[3, 1] =:= (-229)]
  val check2 = summon[MainOpen[3, 6] =:= (-224)]
