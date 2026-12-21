package arfatect.mut.ch.M3_mutable_array

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0184_ClosedHoles:
  type LibV1[U <: Int] <: Int = (U > (-5)) match { case true => ((U * (-2)) - 7); case false => ((U * 2) + 8) }
  type Log0 = InitCol[(-3), 512]
  type Log1[X <: Int] = Write[Log0, 151, (X * 3) + 4]
  type Log2[X <: Int] = Write[Log1[X], 111, 15]
  type Log3[X <: Int] = Write[Log2[X], 297, X + 2]
  type Log4[X <: Int] = Write[Log3[X], 151, Read[Log3[X], 111] + 6]
  type Log5[X <: Int] = Write[Log4[X], 111, Read[Log4[X], 297] + 3]
  type Log6[X <: Int] = Write[Log5[X], 41, 9]
  type Log7[X <: Int] = Write[Log6[X], 211, 17]
  type Log8[X <: Int] = Write[Log7[X], 111, Read[Log7[X], 297] + 1]
  type Log9[X <: Int] = Write[Log8[X], 444, (-2)]
  type Log10[X <: Int] = Write[Log9[X], 416, 0]
  type Log11[X <: Int] = Write[Log10[X], 111, Read[Log10[X], 297] + 2]
  type Log12[X <: Int] = Write[Log11[X], 423, (-8)]
  type MutateArr[L <: WriteLog, K <: Int] <: ColRes[Int, WriteLog] = Tuple1[(Read[L, 151] + Read[L, 297]) + K] match { case Tuple1[s] => ColRes[s + (s + 5), Write[L, 111, s + 5]] }
  type PostArr[L <: WriteLog, M <: Int, Y <: Int] <: Int = Tuple1[Write[L, 84, (M + (Y * 3)) + (-3)]] match { case Tuple1[l2] => (Read[l2, 84] + Read[l2, 111]) + (Read[l2, 135] * 1) }
  type MainOpenH[Lib[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = MutateArr[Log12[X], X] match { case ColRes[u, l1] => PostArr[l1, Lib[u], Y] }
  type MainClosedH = MainOpenH[LibV1, 1, 2]
  val check0 = summon[MainClosedH =:= (-87)]
