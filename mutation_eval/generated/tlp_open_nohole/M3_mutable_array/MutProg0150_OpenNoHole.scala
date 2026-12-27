package arfatect.mut.onh.M3_mutable_array

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0150_OpenNoHole:
  type LibV1[U <: Int] <: Int = (U < 6) match { case true => (U + 7); case false => ((U < 14) match { case true => ((U * 2) - 1); case false => (SafeDiv[U, 3] + 6) }) }
  type Log0 = InitCol[7, 32]
  type Log1[X <: Int] = Write[Log0, 11, (X * 3) + 4]
  type Log2[X <: Int] = Write[Log1[X], 19, 2]
  type Log3[X <: Int] = Write[Log2[X], 20, X + 5]
  type Log4[X <: Int] = Write[Log3[X], 11, Read[Log3[X], 19] + 1]
  type Log5[X <: Int] = Write[Log4[X], 19, Read[Log4[X], 20] + 4]
  type Log6[X <: Int] = Write[Log5[X], 0, (-4)]
  type Log7[X <: Int] = Write[Log6[X], 30, 12]
  type Log8[X <: Int] = Write[Log7[X], 19, Read[Log7[X], 20] + 2]
  type Log9[X <: Int] = Write[Log8[X], 8, 4]
  type MutateArr[L <: WriteLog, K <: Int] <: ColRes[Int, WriteLog] = Tuple1[(Read[L, 11] + Read[L, 20]) + K] match { case Tuple1[s] => ColRes[s + (s + 3), Write[L, 19, s + 3]] }
  type PostArr[L <: WriteLog, M <: Int, Y <: Int] <: Int = Tuple1[Write[L, 12, (M + (Y * (-2))) + (-4)]] match { case Tuple1[l2] => (Read[l2, 12] + Read[l2, 19]) + (Read[l2, 27] * 1) }
  type MainOpen[X <: Int, Y <: Int] <: Int = MutateArr[Log9[X], X] match { case ColRes[u, l1] => PostArr[l1, LibV1[u], Y] }
  val check0 = summon[MainOpen[12, 0] =:= 66]
  val check1 = summon[MainOpen[12, 6] =:= 54]
  val check2 = summon[MainOpen[12, 7] =:= 52]
