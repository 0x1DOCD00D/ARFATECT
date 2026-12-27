package arfatect.mut.onh.M3_mutable_array

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0187_OpenNoHole:
  type LibV1[U <: Int] <: Int = (U < 2) match { case true => (U + 5); case false => ((U < 20) match { case true => ((U * 2) - 4); case false => (SafeDiv[U, 3] + 13) }) }
  type Log0 = InitCol[9, 128]
  type Log1[X <: Int] = Write[Log0, 125, (X * 2) + 2]
  type Log2[X <: Int] = Write[Log1[X], 58, (-3)]
  type Log3[X <: Int] = Write[Log2[X], 50, X + 3]
  type Log4[X <: Int] = Write[Log3[X], 125, Read[Log3[X], 58] + 6]
  type Log5[X <: Int] = Write[Log4[X], 58, Read[Log4[X], 50] + 1]
  type Log6[X <: Int] = Write[Log5[X], 60, (-8)]
  type Log7[X <: Int] = Write[Log6[X], 40, (-7)]
  type Log8[X <: Int] = Write[Log7[X], 58, Read[Log7[X], 50] + 4]
  type MutateArr[L <: WriteLog, K <: Int] <: ColRes[Int, WriteLog] = Tuple1[(Read[L, 125] + Read[L, 50]) + K] match { case Tuple1[s] => ColRes[s + (s + 4), Write[L, 58, s + 4]] }
  type PostArr[L <: WriteLog, M <: Int, Y <: Int] <: Int = Tuple1[Write[L, 9, (M + (Y * 2)) + 4]] match { case Tuple1[l2] => (Read[l2, 9] + Read[l2, 58]) + (Read[l2, 29] * 2) }
  type MainOpen[X <: Int, Y <: Int] <: Int = MutateArr[Log8[X], X] match { case ColRes[u, l1] => PostArr[l1, LibV1[u], Y] }
  val check0 = summon[MainOpen[5, 0] =:= 67]
  val check1 = summon[MainOpen[5, 3] =:= 73]
  val check2 = summon[MainOpen[5, 8] =:= 83]
