package arfatect.mut.onh.M3_mutable_array

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0159_OpenNoHole:
  type LibV1[U <: Int] = ((SafeMod[((U * 3) + 2), 9] * 4) + 3)
  type Log0 = InitCol[(-1), 128]
  type Log1[X <: Int] = Write[Log0, 115, (X * 3) + 1]
  type Log2[X <: Int] = Write[Log1[X], 5, 11]
  type Log3[X <: Int] = Write[Log2[X], 70, X + 8]
  type Log4[X <: Int] = Write[Log3[X], 115, Read[Log3[X], 5] + 6]
  type Log5[X <: Int] = Write[Log4[X], 5, Read[Log4[X], 70] + 5]
  type Log6[X <: Int] = Write[Log5[X], 72, 15]
  type Log7[X <: Int] = Write[Log6[X], 109, 19]
  type Log8[X <: Int] = Write[Log7[X], 5, Read[Log7[X], 70] + 1]
  type Log9[X <: Int] = Write[Log8[X], 121, 12]
  type MutateArr[L <: WriteLog, K <: Int] <: ColRes[Int, WriteLog] = Tuple1[(Read[L, 115] + Read[L, 70]) + K] match { case Tuple1[s] => ColRes[s + (s + 8), Write[L, 5, s + 8]] }
  type PostArr[L <: WriteLog, M <: Int, Y <: Int] <: Int = Tuple1[Write[L, 102, (M + (Y * 2)) + 0]] match { case Tuple1[l2] => (Read[l2, 102] + Read[l2, 5]) + (Read[l2, 110] * 1) }
  type MainOpen[X <: Int, Y <: Int] <: Int = MutateArr[Log9[X], X] match { case ColRes[u, l1] => PostArr[l1, LibV1[u], Y] }
  val check0 = summon[MainOpen[8, (-7)] =:= 45]
  val check1 = summon[MainOpen[8, (-6)] =:= 47]
  val check2 = summon[MainOpen[8, 8] =:= 75]
