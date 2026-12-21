package arfatect.mut.onh.M3_mutable_array

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0197_OpenNoHole:
  type LibV1[U <: Int] = (SafeDiv[((U + 7) * 5), 3] - 9)
  type Log0 = InitCol[9, 1000]
  type Log1[X <: Int] = Write[Log0, 164, (X * 2) + 4]
  type Log2[X <: Int] = Write[Log1[X], 704, 12]
  type Log3[X <: Int] = Write[Log2[X], 261, X + 9]
  type Log4[X <: Int] = Write[Log3[X], 164, Read[Log3[X], 704] + 5]
  type Log5[X <: Int] = Write[Log4[X], 704, Read[Log4[X], 261] + 5]
  type Log6[X <: Int] = Write[Log5[X], 840, 6]
  type Log7[X <: Int] = Write[Log6[X], 968, 0]
  type Log8[X <: Int] = Write[Log7[X], 704, Read[Log7[X], 261] + 4]
  type Log9[X <: Int] = Write[Log8[X], 529, 2]
  type Log10[X <: Int] = Write[Log9[X], 210, 1]
  type MutateArr[L <: WriteLog, K <: Int] <: ColRes[Int, WriteLog] = Tuple1[(Read[L, 164] + Read[L, 261]) + K] match { case Tuple1[s] => ColRes[s + (s + 3), Write[L, 704, s + 3]] }
  type PostArr[L <: WriteLog, M <: Int, Y <: Int] <: Int = Tuple1[Write[L, 374, (M + (Y * 3)) + (-1)]] match { case Tuple1[l2] => (Read[l2, 374] + Read[l2, 704]) + (Read[l2, 265] * 1) }
  type MainOpen[X <: Int, Y <: Int] <: Int = MutateArr[Log10[X], X] match { case ColRes[u, l1] => PostArr[l1, LibV1[u], Y] }
  val check0 = summon[MainOpen[6, (-2)] =:= 177]
  val check1 = summon[MainOpen[6, 3] =:= 192]
  val check2 = summon[MainOpen[6, 5] =:= 198]
