package arfatect.mut.onh.M3_mutable_array

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0195_OpenNoHole:
  type LibV1[U <: Int] <: Int = (U < (-1)) match { case true => (U + 2); case false => ((U < 6) match { case true => ((U * 3) - 9); case false => (SafeDiv[U, 2] + 4) }) }
  type Log0 = InitCol[7, 128]
  type Log1[X <: Int] = Write[Log0, 40, (X * 2) + 4]
  type Log2[X <: Int] = Write[Log1[X], 18, 9]
  type Log3[X <: Int] = Write[Log2[X], 111, X + 3]
  type Log4[X <: Int] = Write[Log3[X], 40, Read[Log3[X], 18] + 6]
  type Log5[X <: Int] = Write[Log4[X], 18, Read[Log4[X], 111] + 2]
  type Log6[X <: Int] = Write[Log5[X], 72, 3]
  type Log7[X <: Int] = Write[Log6[X], 91, 9]
  type Log8[X <: Int] = Write[Log7[X], 18, Read[Log7[X], 111] + 3]
  type Log9[X <: Int] = Write[Log8[X], 4, 2]
  type Log10[X <: Int] = Write[Log9[X], 127, 15]
  type Log11[X <: Int] = Write[Log10[X], 18, Read[Log10[X], 111] + 2]
  type Log12[X <: Int] = Write[Log11[X], 68, 19]
  type MutateArr[L <: WriteLog, K <: Int] <: ColRes[Int, WriteLog] = Tuple1[(Read[L, 40] + Read[L, 111]) + K] match { case Tuple1[s] => ColRes[s + (s + 1), Write[L, 18, s + 1]] }
  type PostArr[L <: WriteLog, M <: Int, Y <: Int] <: Int = Tuple1[Write[L, 54, (M + (Y * 3)) + 4]] match { case Tuple1[l2] => (Read[l2, 54] + Read[l2, 18]) + (Read[l2, 80] * 1) }
  type MainOpen[X <: Int, Y <: Int] <: Int = MutateArr[Log12[X], X] match { case ColRes[u, l1] => PostArr[l1, LibV1[u], Y] }
  val check0 = summon[MainOpen[12, (-1)] =:= 97]
  val check1 = summon[MainOpen[12, 6] =:= 118]
  val check2 = summon[MainOpen[12, 9] =:= 127]
