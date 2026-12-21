package arfatect.mut.onh.M3_mutable_array

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0163_OpenNoHole:
  type LibV1[U <: Int] = (SafeDiv[((U + 9) * 3), 2] - 4)
  type Log0 = InitCol[8, 128]
  type Log1[X <: Int] = Write[Log0, 97, (X * 2) + 7]
  type Log2[X <: Int] = Write[Log1[X], 119, 4]
  type Log3[X <: Int] = Write[Log2[X], 104, X + 3]
  type Log4[X <: Int] = Write[Log3[X], 97, Read[Log3[X], 119] + 3]
  type Log5[X <: Int] = Write[Log4[X], 119, Read[Log4[X], 104] + 5]
  type Log6[X <: Int] = Write[Log5[X], 122, 2]
  type Log7[X <: Int] = Write[Log6[X], 85, 1]
  type Log8[X <: Int] = Write[Log7[X], 119, Read[Log7[X], 104] + 5]
  type Log9[X <: Int] = Write[Log8[X], 86, (-4)]
  type Log10[X <: Int] = Write[Log9[X], 98, 7]
  type Log11[X <: Int] = Write[Log10[X], 119, Read[Log10[X], 104] + 1]
  type MutateArr[L <: WriteLog, K <: Int] <: ColRes[Int, WriteLog] = Tuple1[(Read[L, 97] + Read[L, 104]) + K] match { case Tuple1[s] => ColRes[s + (s + 3), Write[L, 119, s + 3]] }
  type PostArr[L <: WriteLog, M <: Int, Y <: Int] <: Int = Tuple1[Write[L, 90, (M + (Y * 2)) + 7]] match { case Tuple1[l2] => (Read[l2, 90] + Read[l2, 119]) + (Read[l2, 63] * 2) }
  type MainOpen[X <: Int, Y <: Int] <: Int = MutateArr[Log11[X], X] match { case ColRes[u, l1] => PostArr[l1, LibV1[u], Y] }
  val check0 = summon[MainOpen[5, (-7)] =:= 106]
  val check1 = summon[MainOpen[5, 11] =:= 142]
  val check2 = summon[MainOpen[5, 12] =:= 144]
