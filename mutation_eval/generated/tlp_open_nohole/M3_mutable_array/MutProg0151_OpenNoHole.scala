package arfatect.mut.onh.M3_mutable_array

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0151_OpenNoHole:
  type LibV1[U <: Int] = ((SafeMod[((U * 3) + 8), 11] * 2) + 0)
  type Log0 = InitCol[3, 128]
  type Log1[X <: Int] = Write[Log0, 5, (X * 2) + 7]
  type Log2[X <: Int] = Write[Log1[X], 75, 1]
  type Log3[X <: Int] = Write[Log2[X], 91, X + 9]
  type Log4[X <: Int] = Write[Log3[X], 5, Read[Log3[X], 75] + 2]
  type Log5[X <: Int] = Write[Log4[X], 75, Read[Log4[X], 91] + 5]
  type Log6[X <: Int] = Write[Log5[X], 71, 18]
  type Log7[X <: Int] = Write[Log6[X], 121, 16]
  type Log8[X <: Int] = Write[Log7[X], 75, Read[Log7[X], 91] + 3]
  type Log9[X <: Int] = Write[Log8[X], 124, 0]
  type Log10[X <: Int] = Write[Log9[X], 83, (-1)]
  type Log11[X <: Int] = Write[Log10[X], 75, Read[Log10[X], 91] + 3]
  type Log12[X <: Int] = Write[Log11[X], 100, (-4)]
  type Log13[X <: Int] = Write[Log12[X], 16, 17]
  type MutateArr[L <: WriteLog, K <: Int] <: ColRes[Int, WriteLog] = Tuple1[(Read[L, 5] + Read[L, 91]) + K] match { case Tuple1[s] => ColRes[s + (s + 8), Write[L, 75, s + 8]] }
  type PostArr[L <: WriteLog, M <: Int, Y <: Int] <: Int = Tuple1[Write[L, 102, (M + (Y * (-2))) + 5]] match { case Tuple1[l2] => (Read[l2, 102] + Read[l2, 75]) + (Read[l2, 8] * 2) }
  type MainOpen[X <: Int, Y <: Int] <: Int = MutateArr[Log13[X], X] match { case ColRes[u, l1] => PostArr[l1, LibV1[u], Y] }
  val check0 = summon[MainOpen[4, (-7)] =:= 71]
  val check1 = summon[MainOpen[4, 0] =:= 57]
  val check2 = summon[MainOpen[4, 7] =:= 43]
