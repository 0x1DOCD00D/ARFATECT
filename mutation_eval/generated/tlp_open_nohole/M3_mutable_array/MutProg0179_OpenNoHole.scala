package arfatect.mut.onh.M3_mutable_array

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0179_OpenNoHole:
  type LibV1[U <: Int] = (SafeDiv[((U + 12) * 5), 3] - (-2))
  type Log0 = InitCol[7, 128]
  type Log1[X <: Int] = Write[Log0, 18, (X * 2) + 7]
  type Log2[X <: Int] = Write[Log1[X], 54, 8]
  type Log3[X <: Int] = Write[Log2[X], 61, X + 8]
  type Log4[X <: Int] = Write[Log3[X], 18, Read[Log3[X], 54] + 5]
  type Log5[X <: Int] = Write[Log4[X], 54, Read[Log4[X], 61] + 2]
  type Log6[X <: Int] = Write[Log5[X], 15, (-7)]
  type Log7[X <: Int] = Write[Log6[X], 84, 17]
  type Log8[X <: Int] = Write[Log7[X], 54, Read[Log7[X], 61] + 5]
  type Log9[X <: Int] = Write[Log8[X], 60, (-8)]
  type Log10[X <: Int] = Write[Log9[X], 66, 7]
  type Log11[X <: Int] = Write[Log10[X], 54, Read[Log10[X], 61] + 2]
  type MutateArr[L <: WriteLog, K <: Int] <: ColRes[Int, WriteLog] = Tuple1[(Read[L, 18] + Read[L, 61]) + K] match { case Tuple1[s] => ColRes[s + (s + 1), Write[L, 54, s + 1]] }
  type PostArr[L <: WriteLog, M <: Int, Y <: Int] <: Int = Tuple1[Write[L, 32, (M + (Y * (-2))) + 7]] match { case Tuple1[l2] => (Read[l2, 32] + Read[l2, 54]) + (Read[l2, 39] * 2) }
  type MainOpen[X <: Int, Y <: Int] <: Int = MutateArr[Log11[X], X] match { case ColRes[u, l1] => PostArr[l1, LibV1[u], Y] }
  val check0 = summon[MainOpen[7, (-7)] =:= 211]
  val check1 = summon[MainOpen[7, (-3)] =:= 203]
  val check2 = summon[MainOpen[7, 0] =:= 197]
