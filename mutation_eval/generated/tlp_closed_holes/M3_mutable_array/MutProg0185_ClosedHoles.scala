package arfatect.mut.ch.M3_mutable_array

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0185_ClosedHoles:
  type LibV1[U <: Int] = (SafeDiv[((U + 6) * 3), 3] - 2)
  type Log0 = InitCol[9, 1000]
  type Log1[X <: Int] = Write[Log0, 736, (X * 3) + 4]
  type Log2[X <: Int] = Write[Log1[X], 180, (-3)]
  type Log3[X <: Int] = Write[Log2[X], 365, X + 3]
  type Log4[X <: Int] = Write[Log3[X], 736, Read[Log3[X], 180] + 2]
  type Log5[X <: Int] = Write[Log4[X], 180, Read[Log4[X], 365] + 4]
  type Log6[X <: Int] = Write[Log5[X], 896, 5]
  type Log7[X <: Int] = Write[Log6[X], 399, 19]
  type Log8[X <: Int] = Write[Log7[X], 180, Read[Log7[X], 365] + 2]
  type Log9[X <: Int] = Write[Log8[X], 591, 2]
  type MutateArr[L <: WriteLog, K <: Int] <: ColRes[Int, WriteLog] = Tuple1[(Read[L, 736] + Read[L, 365]) + K] match { case Tuple1[s] => ColRes[s + (s + 6), Write[L, 180, s + 6]] }
  type PostArr[L <: WriteLog, M <: Int, Y <: Int] <: Int = Tuple1[Write[L, 949, (M + (Y * (-2))) + 7]] match { case Tuple1[l2] => (Read[l2, 949] + Read[l2, 180]) + (Read[l2, 163] * 2) }
  type MainOpenH[Lib[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = MutateArr[Log9[X], X] match { case ColRes[u, l1] => PostArr[l1, Lib[u], Y] }
  type MainClosedH = MainOpenH[LibV1, 2, (-6)]
  val check0 = summon[MainClosedH =:= 71]
