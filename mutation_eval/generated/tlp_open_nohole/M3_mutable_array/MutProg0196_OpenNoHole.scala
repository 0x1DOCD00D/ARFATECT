package arfatect.mut.onh.M3_mutable_array

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0196_OpenNoHole:
  type LibV1[U <: Int] <: Int = (U > (-5)) match { case true => ((U * (-2)) - 2); case false => ((U * 2) + 9) }
  type Log0 = InitCol[6, 512]
  type Log1[X <: Int] = Write[Log0, 109, (X * 2) + 2]
  type Log2[X <: Int] = Write[Log1[X], 389, 2]
  type Log3[X <: Int] = Write[Log2[X], 198, X + 11]
  type Log4[X <: Int] = Write[Log3[X], 109, Read[Log3[X], 389] + 1]
  type Log5[X <: Int] = Write[Log4[X], 389, Read[Log4[X], 198] + 2]
  type Log6[X <: Int] = Write[Log5[X], 415, 0]
  type Log7[X <: Int] = Write[Log6[X], 472, 11]
  type Log8[X <: Int] = Write[Log7[X], 389, Read[Log7[X], 198] + 3]
  type MutateArr[L <: WriteLog, K <: Int] <: ColRes[Int, WriteLog] = Tuple1[(Read[L, 109] + Read[L, 198]) + K] match { case Tuple1[s] => ColRes[s + (s + 2), Write[L, 389, s + 2]] }
  type PostArr[L <: WriteLog, M <: Int, Y <: Int] <: Int = Tuple1[Write[L, 317, (M + (Y * (-2))) + 0]] match { case Tuple1[l2] => (Read[l2, 317] + Read[l2, 389]) + (Read[l2, 60] * 1) }
  type MainOpen[X <: Int, Y <: Int] <: Int = MutateArr[Log8[X], X] match { case ColRes[u, l1] => PostArr[l1, LibV1[u], Y] }
  val check0 = summon[MainOpen[2, (-7)] =:= (-38)]
  val check1 = summon[MainOpen[2, (-1)] =:= (-50)]
  val check2 = summon[MainOpen[2, 11] =:= (-74)]
