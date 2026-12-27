package arfatect.mut.onh.M3_mutable_array

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0176_OpenNoHole:
  type LibV1[U <: Int] <: Int = (U > 22) match { case true => ((U * 3) - 1); case false => ((U * 2) + 5) }
  type Log0 = InitCol[(-2), 512]
  type Log1[X <: Int] = Write[Log0, 38, (X * 2) + 5]
  type Log2[X <: Int] = Write[Log1[X], 200, 14]
  type Log3[X <: Int] = Write[Log2[X], 82, X + 3]
  type Log4[X <: Int] = Write[Log3[X], 38, Read[Log3[X], 200] + 3]
  type Log5[X <: Int] = Write[Log4[X], 200, Read[Log4[X], 82] + 1]
  type Log6[X <: Int] = Write[Log5[X], 277, 3]
  type Log7[X <: Int] = Write[Log6[X], 190, 5]
  type Log8[X <: Int] = Write[Log7[X], 200, Read[Log7[X], 82] + 4]
  type Log9[X <: Int] = Write[Log8[X], 25, 1]
  type Log10[X <: Int] = Write[Log9[X], 90, (-3)]
  type MutateArr[L <: WriteLog, K <: Int] <: ColRes[Int, WriteLog] = Tuple1[(Read[L, 38] + Read[L, 82]) + K] match { case Tuple1[s] => ColRes[s + (s + 6), Write[L, 200, s + 6]] }
  type PostArr[L <: WriteLog, M <: Int, Y <: Int] <: Int = Tuple1[Write[L, 346, (M + (Y * 2)) + 9]] match { case Tuple1[l2] => (Read[l2, 346] + Read[l2, 200]) + (Read[l2, 334] * 1) }
  type MainOpen[X <: Int, Y <: Int] <: Int = MutateArr[Log10[X], X] match { case ColRes[u, l1] => PostArr[l1, LibV1[u], Y] }
  val check0 = summon[MainOpen[5, 8] =:= 256]
  val check1 = summon[MainOpen[5, 10] =:= 260]
  val check2 = summon[MainOpen[5, 11] =:= 262]
