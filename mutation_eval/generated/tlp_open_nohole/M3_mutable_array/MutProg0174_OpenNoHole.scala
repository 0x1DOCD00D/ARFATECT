package arfatect.mut.onh.M3_mutable_array

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0174_OpenNoHole:
  type LibV1[U <: Int] <: Int = (U < (-2)) match { case true => (U + 2); case false => ((U < 6) match { case true => ((U * 3) - 8); case false => (SafeDiv[U, 4] + 11) }) }
  type Log0 = InitCol[6, 32]
  type Log1[X <: Int] = Write[Log0, 1, (X * 3) + 7]
  type Log2[X <: Int] = Write[Log1[X], 4, 15]
  type Log3[X <: Int] = Write[Log2[X], 29, X + 6]
  type Log4[X <: Int] = Write[Log3[X], 1, Read[Log3[X], 4] + 5]
  type Log5[X <: Int] = Write[Log4[X], 4, Read[Log4[X], 29] + 4]
  type Log6[X <: Int] = Write[Log5[X], 5, (-6)]
  type Log7[X <: Int] = Write[Log6[X], 27, 16]
  type Log8[X <: Int] = Write[Log7[X], 4, Read[Log7[X], 29] + 4]
  type Log9[X <: Int] = Write[Log8[X], 15, 3]
  type Log10[X <: Int] = Write[Log9[X], 20, (-6)]
  type Log11[X <: Int] = Write[Log10[X], 4, Read[Log10[X], 29] + 3]
  type Log12[X <: Int] = Write[Log11[X], 0, (-8)]
  type MutateArr[L <: WriteLog, K <: Int] <: ColRes[Int, WriteLog] = Tuple1[(Read[L, 1] + Read[L, 29]) + K] match { case Tuple1[s] => ColRes[s + (s + 8), Write[L, 4, s + 8]] }
  type PostArr[L <: WriteLog, M <: Int, Y <: Int] <: Int = Tuple1[Write[L, 31, (M + (Y * (-2))) + 8]] match { case Tuple1[l2] => (Read[l2, 31] + Read[l2, 4]) + (Read[l2, 19] * 2) }
  type MainOpen[X <: Int, Y <: Int] <: Int = MutateArr[Log12[X], X] match { case ColRes[u, l1] => PostArr[l1, LibV1[u], Y] }
  val check0 = summon[MainOpen[9, (-8)] =:= 123]
  val check1 = summon[MainOpen[9, (-5)] =:= 117]
  val check2 = summon[MainOpen[9, 1] =:= 105]
