package arfatect.mut.onh.M3_mutable_array

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0160_OpenNoHole:
  type LibV1[U <: Int] <: Int = (U > 20) match { case true => ((U * (-2)) - 7); case false => ((U * 3) + 3) }
  type Log0 = InitCol[7, 512]
  type Log1[X <: Int] = Write[Log0, 361, (X * 3) + 4]
  type Log2[X <: Int] = Write[Log1[X], 369, 14]
  type Log3[X <: Int] = Write[Log2[X], 279, X + 8]
  type Log4[X <: Int] = Write[Log3[X], 361, Read[Log3[X], 369] + 6]
  type Log5[X <: Int] = Write[Log4[X], 369, Read[Log4[X], 279] + 4]
  type Log6[X <: Int] = Write[Log5[X], 454, 9]
  type Log7[X <: Int] = Write[Log6[X], 362, (-6)]
  type Log8[X <: Int] = Write[Log7[X], 369, Read[Log7[X], 279] + 3]
  type MutateArr[L <: WriteLog, K <: Int] <: ColRes[Int, WriteLog] = Tuple1[(Read[L, 361] + Read[L, 279]) + K] match { case Tuple1[s] => ColRes[s + (s + 6), Write[L, 369, s + 6]] }
  type PostArr[L <: WriteLog, M <: Int, Y <: Int] <: Int = Tuple1[Write[L, 441, (M + (Y * (-2))) + 9]] match { case Tuple1[l2] => (Read[l2, 441] + Read[l2, 369]) + (Read[l2, 137] * 1) }
  type MainOpen[X <: Int, Y <: Int] <: Int = MutateArr[Log8[X], X] match { case ColRes[u, l1] => PostArr[l1, LibV1[u], Y] }
  val check0 = summon[MainOpen[11, (-3)] =:= (-141)]
  val check1 = summon[MainOpen[11, 8] =:= (-163)]
  val check2 = summon[MainOpen[11, 13] =:= (-173)]
