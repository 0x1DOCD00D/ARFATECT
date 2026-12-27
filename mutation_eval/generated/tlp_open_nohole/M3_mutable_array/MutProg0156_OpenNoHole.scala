package arfatect.mut.onh.M3_mutable_array

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0156_OpenNoHole:
  type LibV1[U <: Int] = ((SafeMod[((U * 3) + 1), 7] * 2) + (-3))
  type Log0 = InitCol[8, 512]
  type Log1[X <: Int] = Write[Log0, 281, (X * 3) + 2]
  type Log2[X <: Int] = Write[Log1[X], 455, (-2)]
  type Log3[X <: Int] = Write[Log2[X], 223, X + 11]
  type Log4[X <: Int] = Write[Log3[X], 281, Read[Log3[X], 455] + 1]
  type Log5[X <: Int] = Write[Log4[X], 455, Read[Log4[X], 223] + 5]
  type Log6[X <: Int] = Write[Log5[X], 371, 17]
  type Log7[X <: Int] = Write[Log6[X], 133, (-9)]
  type Log8[X <: Int] = Write[Log7[X], 455, Read[Log7[X], 223] + 5]
  type Log9[X <: Int] = Write[Log8[X], 269, 10]
  type Log10[X <: Int] = Write[Log9[X], 39, 14]
  type Log11[X <: Int] = Write[Log10[X], 455, Read[Log10[X], 223] + 5]
  type MutateArr[L <: WriteLog, K <: Int] <: ColRes[Int, WriteLog] = Tuple1[(Read[L, 281] + Read[L, 223]) + K] match { case Tuple1[s] => ColRes[s + (s + 5), Write[L, 455, s + 5]] }
  type PostArr[L <: WriteLog, M <: Int, Y <: Int] <: Int = Tuple1[Write[L, 159, (M + (Y * 2)) + 6]] match { case Tuple1[l2] => (Read[l2, 159] + Read[l2, 455]) + (Read[l2, 185] * 2) }
  type MainOpen[X <: Int, Y <: Int] <: Int = MutateArr[Log11[X], X] match { case ColRes[u, l1] => PostArr[l1, LibV1[u], Y] }
  val check0 = summon[MainOpen[5, (-2)] =:= 46]
  val check1 = summon[MainOpen[5, 5] =:= 60]
  val check2 = summon[MainOpen[5, 7] =:= 64]
