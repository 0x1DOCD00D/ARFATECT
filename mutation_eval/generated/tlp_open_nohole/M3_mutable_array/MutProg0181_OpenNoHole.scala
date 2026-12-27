package arfatect.mut.onh.M3_mutable_array

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0181_OpenNoHole:
  type LibV1[U <: Int] = (SafeDiv[((U + 9) * 5), 3] - (-4))
  type Log0 = InitCol[7, 1000]
  type Log1[X <: Int] = Write[Log0, 944, (X * 3) + 5]
  type Log2[X <: Int] = Write[Log1[X], 723, (-6)]
  type Log3[X <: Int] = Write[Log2[X], 718, X + 3]
  type Log4[X <: Int] = Write[Log3[X], 944, Read[Log3[X], 723] + 4]
  type Log5[X <: Int] = Write[Log4[X], 723, Read[Log4[X], 718] + 5]
  type Log6[X <: Int] = Write[Log5[X], 183, 7]
  type Log7[X <: Int] = Write[Log6[X], 536, 10]
  type Log8[X <: Int] = Write[Log7[X], 723, Read[Log7[X], 718] + 5]
  type MutateArr[L <: WriteLog, K <: Int] <: ColRes[Int, WriteLog] = Tuple1[(Read[L, 944] + Read[L, 718]) + K] match { case Tuple1[s] => ColRes[s + (s + 8), Write[L, 723, s + 8]] }
  type PostArr[L <: WriteLog, M <: Int, Y <: Int] <: Int = Tuple1[Write[L, 15, (M + (Y * (-2))) + (-1)]] match { case Tuple1[l2] => (Read[l2, 15] + Read[l2, 723]) + (Read[l2, 820] * 2) }
  type MainOpen[X <: Int, Y <: Int] <: Int = MutateArr[Log8[X], X] match { case ColRes[u, l1] => PostArr[l1, LibV1[u], Y] }
  val check0 = summon[MainOpen[7, (-2)] =:= 122]
  val check1 = summon[MainOpen[7, 8] =:= 102]
  val check2 = summon[MainOpen[7, 10] =:= 98]
