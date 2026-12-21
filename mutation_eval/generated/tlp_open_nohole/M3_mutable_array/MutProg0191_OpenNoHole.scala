package arfatect.mut.onh.M3_mutable_array

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0191_OpenNoHole:
  type LibV1[U <: Int] = (SafeDiv[((U + 12) * 5), 2] - (-4))
  type Log0 = InitCol[1, 128]
  type Log1[X <: Int] = Write[Log0, 93, (X * 3) + 2]
  type Log2[X <: Int] = Write[Log1[X], 26, (-5)]
  type Log3[X <: Int] = Write[Log2[X], 106, X + 9]
  type Log4[X <: Int] = Write[Log3[X], 93, Read[Log3[X], 26] + 4]
  type Log5[X <: Int] = Write[Log4[X], 26, Read[Log4[X], 106] + 3]
  type Log6[X <: Int] = Write[Log5[X], 121, 3]
  type Log7[X <: Int] = Write[Log6[X], 110, 4]
  type Log8[X <: Int] = Write[Log7[X], 26, Read[Log7[X], 106] + 5]
  type MutateArr[L <: WriteLog, K <: Int] <: ColRes[Int, WriteLog] = Tuple1[(Read[L, 93] + Read[L, 106]) + K] match { case Tuple1[s] => ColRes[s + (s + 6), Write[L, 26, s + 6]] }
  type PostArr[L <: WriteLog, M <: Int, Y <: Int] <: Int = Tuple1[Write[L, 39, (M + (Y * 2)) + 9]] match { case Tuple1[l2] => (Read[l2, 39] + Read[l2, 26]) + (Read[l2, 14] * 2) }
  type MainOpen[X <: Int, Y <: Int] <: Int = MutateArr[Log8[X], X] match { case ColRes[u, l1] => PostArr[l1, LibV1[u], Y] }
  val check0 = summon[MainOpen[5, (-2)] =:= 170]
  val check1 = summon[MainOpen[5, 7] =:= 188]
  val check2 = summon[MainOpen[5, 11] =:= 196]
