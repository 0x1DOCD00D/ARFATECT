package arfatect.mut.onh.M3_mutable_array

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0152_OpenNoHole:
  type LibV1[U <: Int] <: Int = (U < 4) match { case true => (U + 3); case false => ((U < 15) match { case true => ((U * 2) - 6); case false => (SafeDiv[U, 3] + 13) }) }
  type Log0 = InitCol[(-2), 512]
  type Log1[X <: Int] = Write[Log0, 172, (X * 3) + 4]
  type Log2[X <: Int] = Write[Log1[X], 341, 13]
  type Log3[X <: Int] = Write[Log2[X], 424, X + 5]
  type Log4[X <: Int] = Write[Log3[X], 172, Read[Log3[X], 341] + 6]
  type Log5[X <: Int] = Write[Log4[X], 341, Read[Log4[X], 424] + 2]
  type Log6[X <: Int] = Write[Log5[X], 476, (-4)]
  type Log7[X <: Int] = Write[Log6[X], 212, 13]
  type Log8[X <: Int] = Write[Log7[X], 341, Read[Log7[X], 424] + 3]
  type Log9[X <: Int] = Write[Log8[X], 497, 18]
  type Log10[X <: Int] = Write[Log9[X], 21, (-9)]
  type Log11[X <: Int] = Write[Log10[X], 341, Read[Log10[X], 424] + 3]
  type Log12[X <: Int] = Write[Log11[X], 501, 13]
  type MutateArr[L <: WriteLog, K <: Int] <: ColRes[Int, WriteLog] = Tuple1[(Read[L, 172] + Read[L, 424]) + K] match { case Tuple1[s] => ColRes[s + (s + 6), Write[L, 341, s + 6]] }
  type PostArr[L <: WriteLog, M <: Int, Y <: Int] <: Int = Tuple1[Write[L, 247, (M + (Y * 3)) + (-4)]] match { case Tuple1[l2] => (Read[l2, 247] + Read[l2, 341]) + (Read[l2, 432] * 1) }
  type MainOpen[X <: Int, Y <: Int] <: Int = MutateArr[Log12[X], X] match { case ColRes[u, l1] => PostArr[l1, LibV1[u], Y] }
  val check0 = summon[MainOpen[9, (-2)] =:= 79]
  val check1 = summon[MainOpen[9, 0] =:= 85]
  val check2 = summon[MainOpen[9, 5] =:= 100]
