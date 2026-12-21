package arfatect.mut.onh.M3_mutable_array

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0194_OpenNoHole:
  type LibV1[U <: Int] <: Int = (U > 7) match { case true => ((U * 2) - 12); case false => ((U * 2) + 4) }
  type Log0 = InitCol[1, 32]
  type Log1[X <: Int] = Write[Log0, 25, (X * 3) + 1]
  type Log2[X <: Int] = Write[Log1[X], 16, 6]
  type Log3[X <: Int] = Write[Log2[X], 29, X + 10]
  type Log4[X <: Int] = Write[Log3[X], 25, Read[Log3[X], 16] + 5]
  type Log5[X <: Int] = Write[Log4[X], 16, Read[Log4[X], 29] + 4]
  type Log6[X <: Int] = Write[Log5[X], 30, (-8)]
  type Log7[X <: Int] = Write[Log6[X], 31, (-9)]
  type Log8[X <: Int] = Write[Log7[X], 16, Read[Log7[X], 29] + 1]
  type Log9[X <: Int] = Write[Log8[X], 20, 5]
  type MutateArr[L <: WriteLog, K <: Int] <: ColRes[Int, WriteLog] = Tuple1[(Read[L, 25] + Read[L, 29]) + K] match { case Tuple1[s] => ColRes[s + (s + 5), Write[L, 16, s + 5]] }
  type PostArr[L <: WriteLog, M <: Int, Y <: Int] <: Int = Tuple1[Write[L, 18, (M + (Y * 2)) + 5]] match { case Tuple1[l2] => (Read[l2, 18] + Read[l2, 16]) + (Read[l2, 23] * 1) }
  type MainOpen[X <: Int, Y <: Int] <: Int = MutateArr[Log9[X], X] match { case ColRes[u, l1] => PostArr[l1, LibV1[u], Y] }
  val check0 = summon[MainOpen[3, (-5)] =:= 134]
  val check1 = summon[MainOpen[3, 9] =:= 162]
  val check2 = summon[MainOpen[3, 15] =:= 174]
