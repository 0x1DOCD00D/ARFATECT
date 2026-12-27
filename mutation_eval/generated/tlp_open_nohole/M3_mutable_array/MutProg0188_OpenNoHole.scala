package arfatect.mut.onh.M3_mutable_array

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0188_OpenNoHole:
  type LibV1[U <: Int] = ((SafeMod[((U * 2) + 10), 11] * 4) + 6)
  type Log0 = InitCol[4, 512]
  type Log1[X <: Int] = Write[Log0, 136, (X * 2) + 1]
  type Log2[X <: Int] = Write[Log1[X], 0, 7]
  type Log3[X <: Int] = Write[Log2[X], 451, X + 11]
  type Log4[X <: Int] = Write[Log3[X], 136, Read[Log3[X], 0] + 6]
  type Log5[X <: Int] = Write[Log4[X], 0, Read[Log4[X], 451] + 5]
  type Log6[X <: Int] = Write[Log5[X], 225, (-8)]
  type Log7[X <: Int] = Write[Log6[X], 20, 11]
  type Log8[X <: Int] = Write[Log7[X], 0, Read[Log7[X], 451] + 2]
  type Log9[X <: Int] = Write[Log8[X], 337, (-8)]
  type Log10[X <: Int] = Write[Log9[X], 500, (-2)]
  type Log11[X <: Int] = Write[Log10[X], 0, Read[Log10[X], 451] + 1]
  type Log12[X <: Int] = Write[Log11[X], 302, (-1)]
  type Log13[X <: Int] = Write[Log12[X], 437, (-1)]
  type MutateArr[L <: WriteLog, K <: Int] <: ColRes[Int, WriteLog] = Tuple1[(Read[L, 136] + Read[L, 451]) + K] match { case Tuple1[s] => ColRes[s + (s + 1), Write[L, 0, s + 1]] }
  type PostArr[L <: WriteLog, M <: Int, Y <: Int] <: Int = Tuple1[Write[L, 510, (M + (Y * 3)) + 6]] match { case Tuple1[l2] => (Read[l2, 510] + Read[l2, 0]) + (Read[l2, 161] * 2) }
  type MainOpen[X <: Int, Y <: Int] <: Int = MutateArr[Log13[X], X] match { case ColRes[u, l1] => PostArr[l1, LibV1[u], Y] }
  val check0 = summon[MainOpen[4, (-8)] =:= 61]
  val check1 = summon[MainOpen[4, 8] =:= 109]
  val check2 = summon[MainOpen[4, 11] =:= 118]
