package arfatect.mut.onh.M3_mutable_array

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0154_OpenNoHole:
  type LibV1[U <: Int] <: Int = (U > 12) match { case true => ((U * 3) - 8); case false => ((U * 1) + 6) }
  type Log0 = InitCol[4, 32]
  type Log1[X <: Int] = Write[Log0, 14, (X * 3) + 4]
  type Log2[X <: Int] = Write[Log1[X], 28, 8]
  type Log3[X <: Int] = Write[Log2[X], 30, X + 10]
  type Log4[X <: Int] = Write[Log3[X], 14, Read[Log3[X], 28] + 3]
  type Log5[X <: Int] = Write[Log4[X], 28, Read[Log4[X], 30] + 1]
  type Log6[X <: Int] = Write[Log5[X], 26, 2]
  type Log7[X <: Int] = Write[Log6[X], 25, (-4)]
  type Log8[X <: Int] = Write[Log7[X], 28, Read[Log7[X], 30] + 5]
  type Log9[X <: Int] = Write[Log8[X], 21, 5]
  type Log10[X <: Int] = Write[Log9[X], 18, (-8)]
  type Log11[X <: Int] = Write[Log10[X], 28, Read[Log10[X], 30] + 1]
  type Log12[X <: Int] = Write[Log11[X], 29, 4]
  type MutateArr[L <: WriteLog, K <: Int] <: ColRes[Int, WriteLog] = Tuple1[(Read[L, 14] + Read[L, 30]) + K] match { case Tuple1[s] => ColRes[s + (s + 3), Write[L, 28, s + 3]] }
  type PostArr[L <: WriteLog, M <: Int, Y <: Int] <: Int = Tuple1[Write[L, 15, (M + (Y * 3)) + 3]] match { case Tuple1[l2] => (Read[l2, 15] + Read[l2, 28]) + (Read[l2, 4] * 2) }
  type MainOpen[X <: Int, Y <: Int] <: Int = MutateArr[Log12[X], X] match { case ColRes[u, l1] => PostArr[l1, LibV1[u], Y] }
  val check0 = summon[MainOpen[12, (-7)] =:= 309]
  val check1 = summon[MainOpen[12, 6] =:= 348]
  val check2 = summon[MainOpen[12, 11] =:= 363]
