package arfatect.mut.onh.M3_mutable_array

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0182_OpenNoHole:
  type LibV1[U <: Int] = (SafeDiv[((U + 12) * 3), 2] - 5)
  type Log0 = InitCol[2, 32]
  type Log1[X <: Int] = Write[Log0, 10, (X * 2) + 2]
  type Log2[X <: Int] = Write[Log1[X], 11, 14]
  type Log3[X <: Int] = Write[Log2[X], 1, X + 2]
  type Log4[X <: Int] = Write[Log3[X], 10, Read[Log3[X], 11] + 2]
  type Log5[X <: Int] = Write[Log4[X], 11, Read[Log4[X], 1] + 1]
  type Log6[X <: Int] = Write[Log5[X], 9, 5]
  type Log7[X <: Int] = Write[Log6[X], 21, (-7)]
  type Log8[X <: Int] = Write[Log7[X], 11, Read[Log7[X], 1] + 4]
  type Log9[X <: Int] = Write[Log8[X], 2, (-4)]
  type Log10[X <: Int] = Write[Log9[X], 22, 3]
  type Log11[X <: Int] = Write[Log10[X], 11, Read[Log10[X], 1] + 3]
  type Log12[X <: Int] = Write[Log11[X], 6, (-6)]
  type Log13[X <: Int] = Write[Log12[X], 2, 10]
  type MutateArr[L <: WriteLog, K <: Int] <: ColRes[Int, WriteLog] = Tuple1[(Read[L, 10] + Read[L, 1]) + K] match { case Tuple1[s] => ColRes[s + (s + 4), Write[L, 11, s + 4]] }
  type PostArr[L <: WriteLog, M <: Int, Y <: Int] <: Int = Tuple1[Write[L, 30, (M + (Y * 2)) + 7]] match { case Tuple1[l2] => (Read[l2, 30] + Read[l2, 11]) + (Read[l2, 15] * 2) }
  type MainOpen[X <: Int, Y <: Int] <: Int = MutateArr[Log13[X], X] match { case ColRes[u, l1] => PostArr[l1, LibV1[u], Y] }
  val check0 = summon[MainOpen[8, (-4)] =:= 162]
  val check1 = summon[MainOpen[8, 4] =:= 178]
  val check2 = summon[MainOpen[8, 6] =:= 182]
