package arfatect.mut.onh.M3_mutable_array

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0161_OpenNoHole:
  type LibV1[U <: Int] <: Int = (U < (-4)) match { case true => (U + 2); case false => ((U < 8) match { case true => ((U * 3) - 9); case false => (SafeDiv[U, 2] + 14) }) }
  type Log0 = InitCol[0, 1000]
  type Log1[X <: Int] = Write[Log0, 987, (X * 2) + 5]
  type Log2[X <: Int] = Write[Log1[X], 189, 5]
  type Log3[X <: Int] = Write[Log2[X], 668, X + 7]
  type Log4[X <: Int] = Write[Log3[X], 987, Read[Log3[X], 189] + 5]
  type Log5[X <: Int] = Write[Log4[X], 189, Read[Log4[X], 668] + 5]
  type Log6[X <: Int] = Write[Log5[X], 381, 7]
  type Log7[X <: Int] = Write[Log6[X], 460, 5]
  type Log8[X <: Int] = Write[Log7[X], 189, Read[Log7[X], 668] + 2]
  type Log9[X <: Int] = Write[Log8[X], 106, 5]
  type Log10[X <: Int] = Write[Log9[X], 811, 15]
  type MutateArr[L <: WriteLog, K <: Int] <: ColRes[Int, WriteLog] = Tuple1[(Read[L, 987] + Read[L, 668]) + K] match { case Tuple1[s] => ColRes[s + (s + 3), Write[L, 189, s + 3]] }
  type PostArr[L <: WriteLog, M <: Int, Y <: Int] <: Int = Tuple1[Write[L, 612, (M + (Y * 3)) + 4]] match { case Tuple1[l2] => (Read[l2, 612] + Read[l2, 189]) + (Read[l2, 573] * 1) }
  type MainOpen[X <: Int, Y <: Int] <: Int = MutateArr[Log10[X], X] match { case ColRes[u, l1] => PostArr[l1, LibV1[u], Y] }
  val check0 = summon[MainOpen[9, (-3)] =:= 83]
  val check1 = summon[MainOpen[9, (-2)] =:= 86]
  val check2 = summon[MainOpen[9, 7] =:= 113]
