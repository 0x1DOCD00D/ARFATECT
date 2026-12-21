package arfatect.mut.onh.M3_mutable_array

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0167_OpenNoHole:
  type LibV1[U <: Int] = (SafeDiv[((U + 2) * 5), 3] - 4)
  type Log0 = InitCol[8, 128]
  type Log1[X <: Int] = Write[Log0, 89, (X * 2) + 3]
  type Log2[X <: Int] = Write[Log1[X], 93, 4]
  type Log3[X <: Int] = Write[Log2[X], 127, X + 6]
  type Log4[X <: Int] = Write[Log3[X], 89, Read[Log3[X], 93] + 1]
  type Log5[X <: Int] = Write[Log4[X], 93, Read[Log4[X], 127] + 4]
  type Log6[X <: Int] = Write[Log5[X], 71, 3]
  type Log7[X <: Int] = Write[Log6[X], 27, 0]
  type Log8[X <: Int] = Write[Log7[X], 93, Read[Log7[X], 127] + 3]
  type MutateArr[L <: WriteLog, K <: Int] <: ColRes[Int, WriteLog] = Tuple1[(Read[L, 89] + Read[L, 127]) + K] match { case Tuple1[s] => ColRes[s + (s + 3), Write[L, 93, s + 3]] }
  type PostArr[L <: WriteLog, M <: Int, Y <: Int] <: Int = Tuple1[Write[L, 124, (M + (Y * (-2))) + 2]] match { case Tuple1[l2] => (Read[l2, 124] + Read[l2, 93]) + (Read[l2, 99] * 1) }
  type MainOpen[X <: Int, Y <: Int] <: Int = MutateArr[Log8[X], X] match { case ColRes[u, l1] => PostArr[l1, LibV1[u], Y] }
  val check0 = summon[MainOpen[7, (-7)] =:= 139]
  val check1 = summon[MainOpen[7, 12] =:= 101]
  val check2 = summon[MainOpen[7, 14] =:= 97]
