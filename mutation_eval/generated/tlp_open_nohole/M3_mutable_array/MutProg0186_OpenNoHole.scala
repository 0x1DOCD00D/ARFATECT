package arfatect.mut.onh.M3_mutable_array

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0186_OpenNoHole:
  type LibV1[U <: Int] = (SafeDiv[((U + 13) * 5), 3] - 4)
  type Log0 = InitCol[(-3), 32]
  type Log1[X <: Int] = Write[Log0, 2, (X * 2) + 7]
  type Log2[X <: Int] = Write[Log1[X], 29, 7]
  type Log3[X <: Int] = Write[Log2[X], 25, X + 9]
  type Log4[X <: Int] = Write[Log3[X], 2, Read[Log3[X], 29] + 5]
  type Log5[X <: Int] = Write[Log4[X], 29, Read[Log4[X], 25] + 3]
  type Log6[X <: Int] = Write[Log5[X], 24, (-8)]
  type Log7[X <: Int] = Write[Log6[X], 11, 3]
  type Log8[X <: Int] = Write[Log7[X], 29, Read[Log7[X], 25] + 2]
  type Log9[X <: Int] = Write[Log8[X], 23, 19]
  type Log10[X <: Int] = Write[Log9[X], 27, (-7)]
  type Log11[X <: Int] = Write[Log10[X], 29, Read[Log10[X], 25] + 3]
  type Log12[X <: Int] = Write[Log11[X], 5, (-4)]
  type MutateArr[L <: WriteLog, K <: Int] <: ColRes[Int, WriteLog] = Tuple1[(Read[L, 2] + Read[L, 25]) + K] match { case Tuple1[s] => ColRes[s + (s + 5), Write[L, 29, s + 5]] }
  type PostArr[L <: WriteLog, M <: Int, Y <: Int] <: Int = Tuple1[Write[L, 18, (M + (Y * 2)) + 9]] match { case Tuple1[l2] => (Read[l2, 18] + Read[l2, 29]) + (Read[l2, 9] * 1) }
  type MainOpen[X <: Int, Y <: Int] <: Int = MutateArr[Log12[X], X] match { case ColRes[u, l1] => PostArr[l1, LibV1[u], Y] }
  val check0 = summon[MainOpen[5, (-1)] =:= 169]
  val check1 = summon[MainOpen[5, 2] =:= 175]
  val check2 = summon[MainOpen[5, 6] =:= 183]
