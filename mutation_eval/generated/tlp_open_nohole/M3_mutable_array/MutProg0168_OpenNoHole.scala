package arfatect.mut.onh.M3_mutable_array

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0168_OpenNoHole:
  type LibV1[U <: Int] = (SafeDiv[((U + 14) * 4), 3] - (-5))
  type Log0 = InitCol[8, 512]
  type Log1[X <: Int] = Write[Log0, 493, (X * 2) + 6]
  type Log2[X <: Int] = Write[Log1[X], 437, 2]
  type Log3[X <: Int] = Write[Log2[X], 268, X + 8]
  type Log4[X <: Int] = Write[Log3[X], 493, Read[Log3[X], 437] + 1]
  type Log5[X <: Int] = Write[Log4[X], 437, Read[Log4[X], 268] + 1]
  type Log6[X <: Int] = Write[Log5[X], 134, 11]
  type Log7[X <: Int] = Write[Log6[X], 92, 3]
  type Log8[X <: Int] = Write[Log7[X], 437, Read[Log7[X], 268] + 1]
  type Log9[X <: Int] = Write[Log8[X], 333, (-7)]
  type Log10[X <: Int] = Write[Log9[X], 432, 9]
  type Log11[X <: Int] = Write[Log10[X], 437, Read[Log10[X], 268] + 4]
  type MutateArr[L <: WriteLog, K <: Int] <: ColRes[Int, WriteLog] = Tuple1[(Read[L, 493] + Read[L, 268]) + K] match { case Tuple1[s] => ColRes[s + (s + 3), Write[L, 437, s + 3]] }
  type PostArr[L <: WriteLog, M <: Int, Y <: Int] <: Int = Tuple1[Write[L, 278, (M + (Y * 2)) + 3]] match { case Tuple1[l2] => (Read[l2, 278] + Read[l2, 437]) + (Read[l2, 340] * 1) }
  type MainOpen[X <: Int, Y <: Int] <: Int = MutateArr[Log11[X], X] match { case ColRes[u, l1] => PostArr[l1, LibV1[u], Y] }
  val check0 = summon[MainOpen[5, 1] =:= 120]
  val check1 = summon[MainOpen[5, 4] =:= 126]
  val check2 = summon[MainOpen[5, 12] =:= 142]
