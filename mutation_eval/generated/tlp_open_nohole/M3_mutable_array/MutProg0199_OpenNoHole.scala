package arfatect.mut.onh.M3_mutable_array

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0199_OpenNoHole:
  type LibV1[U <: Int] = ((SafeMod[((U * 5) + 5), 11] * 2) + 5)
  type Log0 = InitCol[8, 128]
  type Log1[X <: Int] = Write[Log0, 55, (X * 3) + 6]
  type Log2[X <: Int] = Write[Log1[X], 21, 6]
  type Log3[X <: Int] = Write[Log2[X], 88, X + 10]
  type Log4[X <: Int] = Write[Log3[X], 55, Read[Log3[X], 21] + 3]
  type Log5[X <: Int] = Write[Log4[X], 21, Read[Log4[X], 88] + 5]
  type Log6[X <: Int] = Write[Log5[X], 33, 19]
  type Log7[X <: Int] = Write[Log6[X], 72, 10]
  type Log8[X <: Int] = Write[Log7[X], 21, Read[Log7[X], 88] + 2]
  type MutateArr[L <: WriteLog, K <: Int] <: ColRes[Int, WriteLog] = Tuple1[(Read[L, 55] + Read[L, 88]) + K] match { case Tuple1[s] => ColRes[s + (s + 3), Write[L, 21, s + 3]] }
  type PostArr[L <: WriteLog, M <: Int, Y <: Int] <: Int = Tuple1[Write[L, 126, (M + (Y * (-2))) + (-5)]] match { case Tuple1[l2] => (Read[l2, 126] + Read[l2, 21]) + (Read[l2, 22] * 2) }
  type MainOpen[X <: Int, Y <: Int] <: Int = MutateArr[Log8[X], X] match { case ColRes[u, l1] => PostArr[l1, LibV1[u], Y] }
  val check0 = summon[MainOpen[4, (-2)] =:= 58]
  val check1 = summon[MainOpen[4, (-1)] =:= 56]
  val check2 = summon[MainOpen[4, 6] =:= 42]
