package arfatect.mut.onh.M3_mutable_array

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0164_OpenNoHole:
  type LibV1[U <: Int] <: Int = (U < 2) match { case true => (U + 2); case false => ((U < 10) match { case true => ((U * 2) - 4); case false => (SafeDiv[U, 4] + 9) }) }
  type Log0 = InitCol[(-1), 512]
  type Log1[X <: Int] = Write[Log0, 32, (X * 2) + 7]
  type Log2[X <: Int] = Write[Log1[X], 312, (-2)]
  type Log3[X <: Int] = Write[Log2[X], 398, X + 3]
  type Log4[X <: Int] = Write[Log3[X], 32, Read[Log3[X], 312] + 3]
  type Log5[X <: Int] = Write[Log4[X], 312, Read[Log4[X], 398] + 2]
  type Log6[X <: Int] = Write[Log5[X], 111, 3]
  type Log7[X <: Int] = Write[Log6[X], 308, 12]
  type Log8[X <: Int] = Write[Log7[X], 312, Read[Log7[X], 398] + 1]
  type Log9[X <: Int] = Write[Log8[X], 36, 0]
  type Log10[X <: Int] = Write[Log9[X], 421, 4]
  type MutateArr[L <: WriteLog, K <: Int] <: ColRes[Int, WriteLog] = Tuple1[(Read[L, 32] + Read[L, 398]) + K] match { case Tuple1[s] => ColRes[s + (s + 2), Write[L, 312, s + 2]] }
  type PostArr[L <: WriteLog, M <: Int, Y <: Int] <: Int = Tuple1[Write[L, 155, (M + (Y * 3)) + 4]] match { case Tuple1[l2] => (Read[l2, 155] + Read[l2, 312]) + (Read[l2, 43] * 2) }
  type MainOpen[X <: Int, Y <: Int] <: Int = MutateArr[Log10[X], X] match { case ColRes[u, l1] => PostArr[l1, LibV1[u], Y] }
  val check0 = summon[MainOpen[8, 5] =:= 58]
  val check1 = summon[MainOpen[8, 6] =:= 61]
  val check2 = summon[MainOpen[8, 13] =:= 82]
