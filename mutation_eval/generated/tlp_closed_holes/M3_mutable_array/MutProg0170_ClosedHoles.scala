package arfatect.mut.ch.M3_mutable_array

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0170_ClosedHoles:
  type LibV1[U <: Int] = ((SafeMod[((U * 3) + 3), 11] * 2) + 6)
  type Log0 = InitCol[1, 32]
  type Log1[X <: Int] = Write[Log0, 19, (X * 3) + 7]
  type Log2[X <: Int] = Write[Log1[X], 12, 3]
  type Log3[X <: Int] = Write[Log2[X], 10, X + 8]
  type Log4[X <: Int] = Write[Log3[X], 19, Read[Log3[X], 12] + 5]
  type Log5[X <: Int] = Write[Log4[X], 12, Read[Log4[X], 10] + 4]
  type Log6[X <: Int] = Write[Log5[X], 11, 3]
  type Log7[X <: Int] = Write[Log6[X], 9, 9]
  type Log8[X <: Int] = Write[Log7[X], 12, Read[Log7[X], 10] + 1]
  type MutateArr[L <: WriteLog, K <: Int] <: ColRes[Int, WriteLog] = Tuple1[(Read[L, 19] + Read[L, 10]) + K] match { case Tuple1[s] => ColRes[s + (s + 5), Write[L, 12, s + 5]] }
  type PostArr[L <: WriteLog, M <: Int, Y <: Int] <: Int = Tuple1[Write[L, 17, (M + (Y * (-2))) + (-2)]] match { case Tuple1[l2] => (Read[l2, 17] + Read[l2, 12]) + (Read[l2, 18] * 2) }
  type MainOpenH[Lib[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = MutateArr[Log8[X], X] match { case ColRes[u, l1] => PostArr[l1, Lib[u], Y] }
  type MainClosedH = MainOpenH[LibV1, 12, (-7)]
  val check0 = summon[MainClosedH =:= 75]
