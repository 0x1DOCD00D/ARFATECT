package arfatect.mut.onh.M3_mutable_array

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0162_OpenNoHole:
  type LibV1[U <: Int] <: Int = (U < 1) match { case true => (U + 7); case false => ((U < 8) match { case true => ((U * 2) - 7); case false => (SafeDiv[U, 4] + 11) }) }
  type Log0 = InitCol[(-1), 32]
  type Log1[X <: Int] = Write[Log0, 27, (X * 2) + 6]
  type Log2[X <: Int] = Write[Log1[X], 1, 13]
  type Log3[X <: Int] = Write[Log2[X], 29, X + 11]
  type Log4[X <: Int] = Write[Log3[X], 27, Read[Log3[X], 1] + 4]
  type Log5[X <: Int] = Write[Log4[X], 1, Read[Log4[X], 29] + 5]
  type Log6[X <: Int] = Write[Log5[X], 6, 18]
  type Log7[X <: Int] = Write[Log6[X], 19, (-2)]
  type Log8[X <: Int] = Write[Log7[X], 1, Read[Log7[X], 29] + 1]
  type Log9[X <: Int] = Write[Log8[X], 9, (-7)]
  type MutateArr[L <: WriteLog, K <: Int] <: ColRes[Int, WriteLog] = Tuple1[(Read[L, 27] + Read[L, 29]) + K] match { case Tuple1[s] => ColRes[s + (s + 5), Write[L, 1, s + 5]] }
  type PostArr[L <: WriteLog, M <: Int, Y <: Int] <: Int = Tuple1[Write[L, 13, (M + (Y * 3)) + (-3)]] match { case Tuple1[l2] => (Read[l2, 13] + Read[l2, 1]) + (Read[l2, 18] * 2) }
  type MainOpen[X <: Int, Y <: Int] <: Int = MutateArr[Log9[X], X] match { case ColRes[u, l1] => PostArr[l1, LibV1[u], Y] }
  val check0 = summon[MainOpen[4, 7] =:= 87]
  val check1 = summon[MainOpen[4, 12] =:= 102]
  val check2 = summon[MainOpen[4, 13] =:= 105]
