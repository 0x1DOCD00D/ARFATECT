package arfatect.mut.onh.M3_mutable_array

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0173_OpenNoHole:
  type LibV1[U <: Int] <: Int = (U < 1) match { case true => (U + 10); case false => ((U < 15) match { case true => ((U * 3) - 9); case false => (SafeDiv[U, 4] + 5) }) }
  type Log0 = InitCol[6, 1000]
  type Log1[X <: Int] = Write[Log0, 898, (X * 3) + 2]
  type Log2[X <: Int] = Write[Log1[X], 527, (-3)]
  type Log3[X <: Int] = Write[Log2[X], 642, X + 11]
  type Log4[X <: Int] = Write[Log3[X], 898, Read[Log3[X], 527] + 4]
  type Log5[X <: Int] = Write[Log4[X], 527, Read[Log4[X], 642] + 4]
  type Log6[X <: Int] = Write[Log5[X], 945, 19]
  type Log7[X <: Int] = Write[Log6[X], 360, (-8)]
  type Log8[X <: Int] = Write[Log7[X], 527, Read[Log7[X], 642] + 5]
  type Log9[X <: Int] = Write[Log8[X], 911, 6]
  type Log10[X <: Int] = Write[Log9[X], 741, 10]
  type Log11[X <: Int] = Write[Log10[X], 527, Read[Log10[X], 642] + 4]
  type Log12[X <: Int] = Write[Log11[X], 67, 9]
  type MutateArr[L <: WriteLog, K <: Int] <: ColRes[Int, WriteLog] = Tuple1[(Read[L, 898] + Read[L, 642]) + K] match { case Tuple1[s] => ColRes[s + (s + 1), Write[L, 527, s + 1]] }
  type PostArr[L <: WriteLog, M <: Int, Y <: Int] <: Int = Tuple1[Write[L, 974, (M + (Y * (-2))) + 0]] match { case Tuple1[l2] => (Read[l2, 974] + Read[l2, 527]) + (Read[l2, 414] * 2) }
  type MainOpen[X <: Int, Y <: Int] <: Int = MutateArr[Log12[X], X] match { case ColRes[u, l1] => PostArr[l1, LibV1[u], Y] }
  val check0 = summon[MainOpen[5, (-8)] =:= 67]
  val check1 = summon[MainOpen[5, 1] =:= 49]
  val check2 = summon[MainOpen[5, 8] =:= 35]
