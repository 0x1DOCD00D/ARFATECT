package arfatect.mut.onh.M3_mutable_array

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0190_OpenNoHole:
  type LibV1[U <: Int] = (SafeDiv[((U + 3) * 5), 3] - (-5))
  type Log0 = InitCol[1, 32]
  type Log1[X <: Int] = Write[Log0, 28, (X * 3) + 5]
  type Log2[X <: Int] = Write[Log1[X], 2, 4]
  type Log3[X <: Int] = Write[Log2[X], 15, X + 11]
  type Log4[X <: Int] = Write[Log3[X], 28, Read[Log3[X], 2] + 3]
  type Log5[X <: Int] = Write[Log4[X], 2, Read[Log4[X], 15] + 5]
  type Log6[X <: Int] = Write[Log5[X], 11, 7]
  type Log7[X <: Int] = Write[Log6[X], 24, 10]
  type Log8[X <: Int] = Write[Log7[X], 2, Read[Log7[X], 15] + 5]
  type Log9[X <: Int] = Write[Log8[X], 25, (-9)]
  type Log10[X <: Int] = Write[Log9[X], 19, 11]
  type Log11[X <: Int] = Write[Log10[X], 2, Read[Log10[X], 15] + 2]
  type Log12[X <: Int] = Write[Log11[X], 20, 12]
  type Log13[X <: Int] = Write[Log12[X], 27, 10]
  type MutateArr[L <: WriteLog, K <: Int] <: ColRes[Int, WriteLog] = Tuple1[(Read[L, 28] + Read[L, 15]) + K] match { case Tuple1[s] => ColRes[s + (s + 3), Write[L, 2, s + 3]] }
  type PostArr[L <: WriteLog, M <: Int, Y <: Int] <: Int = Tuple1[Write[L, 23, (M + (Y * 3)) + 9]] match { case Tuple1[l2] => (Read[l2, 23] + Read[l2, 2]) + (Read[l2, 13] * 2) }
  type MainOpen[X <: Int, Y <: Int] <: Int = MutateArr[Log13[X], X] match { case ColRes[u, l1] => PostArr[l1, LibV1[u], Y] }
  val check0 = summon[MainOpen[11, (-8)] =:= 178]
  val check1 = summon[MainOpen[11, 5] =:= 217]
  val check2 = summon[MainOpen[11, 14] =:= 244]
