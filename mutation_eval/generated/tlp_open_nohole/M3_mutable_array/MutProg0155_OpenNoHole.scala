package arfatect.mut.onh.M3_mutable_array

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0155_OpenNoHole:
  type LibV1[U <: Int] <: Int = (U < 6) match { case true => (U + 7); case false => ((U < 19) match { case true => ((U * 2) - 4); case false => (SafeDiv[U, 3] + 9) }) }
  type Log0 = InitCol[4, 128]
  type Log1[X <: Int] = Write[Log0, 76, (X * 3) + 2]
  type Log2[X <: Int] = Write[Log1[X], 112, 14]
  type Log3[X <: Int] = Write[Log2[X], 59, X + 4]
  type Log4[X <: Int] = Write[Log3[X], 76, Read[Log3[X], 112] + 5]
  type Log5[X <: Int] = Write[Log4[X], 112, Read[Log4[X], 59] + 3]
  type Log6[X <: Int] = Write[Log5[X], 53, (-9)]
  type Log7[X <: Int] = Write[Log6[X], 110, (-9)]
  type Log8[X <: Int] = Write[Log7[X], 112, Read[Log7[X], 59] + 4]
  type Log9[X <: Int] = Write[Log8[X], 120, 0]
  type Log10[X <: Int] = Write[Log9[X], 79, 7]
  type Log11[X <: Int] = Write[Log10[X], 112, Read[Log10[X], 59] + 2]
  type Log12[X <: Int] = Write[Log11[X], 4, 8]
  type MutateArr[L <: WriteLog, K <: Int] <: ColRes[Int, WriteLog] = Tuple1[(Read[L, 76] + Read[L, 59]) + K] match { case Tuple1[s] => ColRes[s + (s + 1), Write[L, 112, s + 1]] }
  type PostArr[L <: WriteLog, M <: Int, Y <: Int] <: Int = Tuple1[Write[L, 3, (M + (Y * (-2))) + (-3)]] match { case Tuple1[l2] => (Read[l2, 3] + Read[l2, 112]) + (Read[l2, 63] * 1) }
  type MainOpen[X <: Int, Y <: Int] <: Int = MutateArr[Log12[X], X] match { case ColRes[u, l1] => PostArr[l1, LibV1[u], Y] }
  val check0 = summon[MainOpen[12, (-2)] =:= 93]
  val check1 = summon[MainOpen[12, 5] =:= 79]
  val check2 = summon[MainOpen[12, 12] =:= 65]
