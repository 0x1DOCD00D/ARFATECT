package arfatect.mut.onh.M3_mutable_array

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0166_OpenNoHole:
  type LibV1[U <: Int] <: Int = (U < 4) match { case true => (U + 2); case false => ((U < 21) match { case true => ((U * 3) - 2); case false => (SafeDiv[U, 2] + 6) }) }
  type Log0 = InitCol[1, 32]
  type Log1[X <: Int] = Write[Log0, 4, (X * 2) + 2]
  type Log2[X <: Int] = Write[Log1[X], 29, 13]
  type Log3[X <: Int] = Write[Log2[X], 27, X + 11]
  type Log4[X <: Int] = Write[Log3[X], 4, Read[Log3[X], 29] + 4]
  type Log5[X <: Int] = Write[Log4[X], 29, Read[Log4[X], 27] + 2]
  type Log6[X <: Int] = Write[Log5[X], 9, (-9)]
  type Log7[X <: Int] = Write[Log6[X], 16, 1]
  type Log8[X <: Int] = Write[Log7[X], 29, Read[Log7[X], 27] + 4]
  type MutateArr[L <: WriteLog, K <: Int] <: ColRes[Int, WriteLog] = Tuple1[(Read[L, 4] + Read[L, 27]) + K] match { case Tuple1[s] => ColRes[s + (s + 3), Write[L, 29, s + 3]] }
  type PostArr[L <: WriteLog, M <: Int, Y <: Int] <: Int = Tuple1[Write[L, 18, (M + (Y * (-2))) + (-4)]] match { case Tuple1[l2] => (Read[l2, 18] + Read[l2, 29]) + (Read[l2, 25] * 2) }
  type MainOpen[X <: Int, Y <: Int] <: Int = MutateArr[Log8[X], X] match { case ColRes[u, l1] => PostArr[l1, LibV1[u], Y] }
  val check0 = summon[MainOpen[5, (-5)] =:= 94]
  val check1 = summon[MainOpen[5, 0] =:= 84]
  val check2 = summon[MainOpen[5, 8] =:= 68]
