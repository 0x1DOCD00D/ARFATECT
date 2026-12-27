package arfatect.mut.onh.M3_mutable_array

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0158_OpenNoHole:
  type LibV1[U <: Int] <: Int = (U > 17) match { case true => ((U * 3) - 2); case false => ((U * 2) + 2) }
  type Log0 = InitCol[2, 32]
  type Log1[X <: Int] = Write[Log0, 5, (X * 3) + 6]
  type Log2[X <: Int] = Write[Log1[X], 15, (-1)]
  type Log3[X <: Int] = Write[Log2[X], 27, X + 11]
  type Log4[X <: Int] = Write[Log3[X], 5, Read[Log3[X], 15] + 1]
  type Log5[X <: Int] = Write[Log4[X], 15, Read[Log4[X], 27] + 5]
  type Log6[X <: Int] = Write[Log5[X], 19, 19]
  type Log7[X <: Int] = Write[Log6[X], 11, 13]
  type Log8[X <: Int] = Write[Log7[X], 15, Read[Log7[X], 27] + 2]
  type Log9[X <: Int] = Write[Log8[X], 6, 1]
  type Log10[X <: Int] = Write[Log9[X], 25, 12]
  type Log11[X <: Int] = Write[Log10[X], 15, Read[Log10[X], 27] + 2]
  type Log12[X <: Int] = Write[Log11[X], 21, 7]
  type MutateArr[L <: WriteLog, K <: Int] <: ColRes[Int, WriteLog] = Tuple1[(Read[L, 5] + Read[L, 27]) + K] match { case Tuple1[s] => ColRes[s + (s + 6), Write[L, 15, s + 6]] }
  type PostArr[L <: WriteLog, M <: Int, Y <: Int] <: Int = Tuple1[Write[L, 31, (M + (Y * (-2))) + 7]] match { case Tuple1[l2] => (Read[l2, 31] + Read[l2, 15]) + (Read[l2, 9] * 1) }
  type MainOpen[X <: Int, Y <: Int] <: Int = MutateArr[Log12[X], X] match { case ColRes[u, l1] => PostArr[l1, LibV1[u], Y] }
  val check0 = summon[MainOpen[10, (-8)] =:= 264]
  val check1 = summon[MainOpen[10, 6] =:= 236]
  val check2 = summon[MainOpen[10, 7] =:= 234]
