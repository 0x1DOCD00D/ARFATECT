package arfatect.mut.onh.M3_mutable_array

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0175_OpenNoHole:
  type LibV1[U <: Int] = (SafeDiv[((U + 7) * 3), 2] - 6)
  type Log0 = InitCol[(-1), 128]
  type Log1[X <: Int] = Write[Log0, 1, (X * 2) + 5]
  type Log2[X <: Int] = Write[Log1[X], 3, 11]
  type Log3[X <: Int] = Write[Log2[X], 18, X + 10]
  type Log4[X <: Int] = Write[Log3[X], 1, Read[Log3[X], 3] + 3]
  type Log5[X <: Int] = Write[Log4[X], 3, Read[Log4[X], 18] + 2]
  type Log6[X <: Int] = Write[Log5[X], 110, 11]
  type Log7[X <: Int] = Write[Log6[X], 84, (-4)]
  type Log8[X <: Int] = Write[Log7[X], 3, Read[Log7[X], 18] + 1]
  type Log9[X <: Int] = Write[Log8[X], 17, 19]
  type Log10[X <: Int] = Write[Log9[X], 78, 0]
  type Log11[X <: Int] = Write[Log10[X], 3, Read[Log10[X], 18] + 3]
  type MutateArr[L <: WriteLog, K <: Int] <: ColRes[Int, WriteLog] = Tuple1[(Read[L, 1] + Read[L, 18]) + K] match { case Tuple1[s] => ColRes[s + (s + 4), Write[L, 3, s + 4]] }
  type PostArr[L <: WriteLog, M <: Int, Y <: Int] <: Int = Tuple1[Write[L, 91, (M + (Y * (-2))) + (-3)]] match { case Tuple1[l2] => (Read[l2, 91] + Read[l2, 3]) + (Read[l2, 65] * 2) }
  type MainOpen[X <: Int, Y <: Int] <: Int = MutateArr[Log11[X], X] match { case ColRes[u, l1] => PostArr[l1, LibV1[u], Y] }
  val check0 = summon[MainOpen[6, (-8)] =:= 169]
  val check1 = summon[MainOpen[6, 5] =:= 143]
  val check2 = summon[MainOpen[6, 13] =:= 127]
