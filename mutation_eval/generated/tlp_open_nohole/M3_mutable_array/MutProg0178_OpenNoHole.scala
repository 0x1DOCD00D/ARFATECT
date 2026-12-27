package arfatect.mut.onh.M3_mutable_array

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0178_OpenNoHole:
  type LibV1[U <: Int] <: Int = (U > 10) match { case true => ((U * (-2)) - 10); case false => ((U * 2) + 4) }
  type Log0 = InitCol[8, 32]
  type Log1[X <: Int] = Write[Log0, 13, (X * 3) + 1]
  type Log2[X <: Int] = Write[Log1[X], 21, (-2)]
  type Log3[X <: Int] = Write[Log2[X], 1, X + 4]
  type Log4[X <: Int] = Write[Log3[X], 13, Read[Log3[X], 21] + 2]
  type Log5[X <: Int] = Write[Log4[X], 21, Read[Log4[X], 1] + 2]
  type Log6[X <: Int] = Write[Log5[X], 27, 2]
  type Log7[X <: Int] = Write[Log6[X], 28, 0]
  type Log8[X <: Int] = Write[Log7[X], 21, Read[Log7[X], 1] + 5]
  type Log9[X <: Int] = Write[Log8[X], 16, 6]
  type Log10[X <: Int] = Write[Log9[X], 23, 15]
  type Log11[X <: Int] = Write[Log10[X], 21, Read[Log10[X], 1] + 3]
  type MutateArr[L <: WriteLog, K <: Int] <: ColRes[Int, WriteLog] = Tuple1[(Read[L, 13] + Read[L, 1]) + K] match { case Tuple1[s] => ColRes[s + (s + 4), Write[L, 21, s + 4]] }
  type PostArr[L <: WriteLog, M <: Int, Y <: Int] <: Int = Tuple1[Write[L, 11, (M + (Y * 2)) + (-2)]] match { case Tuple1[l2] => (Read[l2, 11] + Read[l2, 21]) + (Read[l2, 7] * 2) }
  type MainOpen[X <: Int, Y <: Int] <: Int = MutateArr[Log11[X], X] match { case ColRes[u, l1] => PostArr[l1, LibV1[u], Y] }
  val check0 = summon[MainOpen[1, (-2)] =:= (-22)]
  val check1 = summon[MainOpen[1, 3] =:= (-12)]
  val check2 = summon[MainOpen[1, 5] =:= (-8)]
