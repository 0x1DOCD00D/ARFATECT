package arfatect.mut.onh.M3_mutable_array

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0171_OpenNoHole:
  type LibV1[U <: Int] = ((SafeMod[((U * 2) + 4), 11] * 2) + 0)
  type Log0 = InitCol[(-4), 128]
  type Log1[X <: Int] = Write[Log0, 61, (X * 3) + 6]
  type Log2[X <: Int] = Write[Log1[X], 70, 0]
  type Log3[X <: Int] = Write[Log2[X], 98, X + 8]
  type Log4[X <: Int] = Write[Log3[X], 61, Read[Log3[X], 70] + 3]
  type Log5[X <: Int] = Write[Log4[X], 70, Read[Log4[X], 98] + 4]
  type Log6[X <: Int] = Write[Log5[X], 81, 7]
  type Log7[X <: Int] = Write[Log6[X], 91, 17]
  type Log8[X <: Int] = Write[Log7[X], 70, Read[Log7[X], 98] + 3]
  type Log9[X <: Int] = Write[Log8[X], 16, 12]
  type Log10[X <: Int] = Write[Log9[X], 113, (-9)]
  type Log11[X <: Int] = Write[Log10[X], 70, Read[Log10[X], 98] + 2]
  type Log12[X <: Int] = Write[Log11[X], 118, (-7)]
  type Log13[X <: Int] = Write[Log12[X], 50, 2]
  type MutateArr[L <: WriteLog, K <: Int] <: ColRes[Int, WriteLog] = Tuple1[(Read[L, 61] + Read[L, 98]) + K] match { case Tuple1[s] => ColRes[s + (s + 8), Write[L, 70, s + 8]] }
  type PostArr[L <: WriteLog, M <: Int, Y <: Int] <: Int = Tuple1[Write[L, 19, (M + (Y * (-2))) + (-3)]] match { case Tuple1[l2] => (Read[l2, 19] + Read[l2, 70]) + (Read[l2, 38] * 1) }
  type MainOpen[X <: Int, Y <: Int] <: Int = MutateArr[Log13[X], X] match { case ColRes[u, l1] => PostArr[l1, LibV1[u], Y] }
  val check0 = summon[MainOpen[4, (-2)] =:= 40]
  val check1 = summon[MainOpen[4, 5] =:= 26]
  val check2 = summon[MainOpen[4, 11] =:= 14]
