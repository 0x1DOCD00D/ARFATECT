package arfatect.mut.onh.M3_mutable_array

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0198_OpenNoHole:
  type LibV1[U <: Int] <: Int = (U < 2) match { case true => (U + 7); case false => ((U < 17) match { case true => ((U * 2) - 3); case false => (SafeDiv[U, 2] + 13) }) }
  type Log0 = InitCol[(-1), 32]
  type Log1[X <: Int] = Write[Log0, 28, (X * 3) + 1]
  type Log2[X <: Int] = Write[Log1[X], 9, (-4)]
  type Log3[X <: Int] = Write[Log2[X], 27, X + 10]
  type Log4[X <: Int] = Write[Log3[X], 28, Read[Log3[X], 9] + 3]
  type Log5[X <: Int] = Write[Log4[X], 9, Read[Log4[X], 27] + 4]
  type Log6[X <: Int] = Write[Log5[X], 25, (-3)]
  type Log7[X <: Int] = Write[Log6[X], 11, (-9)]
  type Log8[X <: Int] = Write[Log7[X], 9, Read[Log7[X], 27] + 5]
  type Log9[X <: Int] = Write[Log8[X], 12, 7]
  type MutateArr[L <: WriteLog, K <: Int] <: ColRes[Int, WriteLog] = Tuple1[(Read[L, 28] + Read[L, 27]) + K] match { case Tuple1[s] => ColRes[s + (s + 1), Write[L, 9, s + 1]] }
  type PostArr[L <: WriteLog, M <: Int, Y <: Int] <: Int = Tuple1[Write[L, 26, (M + (Y * 3)) + 6]] match { case Tuple1[l2] => (Read[l2, 26] + Read[l2, 9]) + (Read[l2, 20] * 2) }
  type MainOpen[X <: Int, Y <: Int] <: Int = MutateArr[Log9[X], X] match { case ColRes[u, l1] => PostArr[l1, LibV1[u], Y] }
  val check0 = summon[MainOpen[9, 3] =:= 81]
  val check1 = summon[MainOpen[9, 7] =:= 93]
  val check2 = summon[MainOpen[9, 11] =:= 105]
