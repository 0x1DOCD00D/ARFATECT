package arfatect.mut.onh.M3_mutable_array

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0183_OpenNoHole:
  type LibV1[U <: Int] <: Int = (U > 10) match { case true => ((U * (-2)) - 3); case false => ((U * 1) + 3) }
  type Log0 = InitCol[(-3), 128]
  type Log1[X <: Int] = Write[Log0, 94, (X * 2) + 1]
  type Log2[X <: Int] = Write[Log1[X], 43, 2]
  type Log3[X <: Int] = Write[Log2[X], 87, X + 4]
  type Log4[X <: Int] = Write[Log3[X], 94, Read[Log3[X], 43] + 4]
  type Log5[X <: Int] = Write[Log4[X], 43, Read[Log4[X], 87] + 4]
  type Log6[X <: Int] = Write[Log5[X], 1, 9]
  type Log7[X <: Int] = Write[Log6[X], 45, 0]
  type Log8[X <: Int] = Write[Log7[X], 43, Read[Log7[X], 87] + 3]
  type Log9[X <: Int] = Write[Log8[X], 90, 19]
  type Log10[X <: Int] = Write[Log9[X], 25, 17]
  type Log11[X <: Int] = Write[Log10[X], 43, Read[Log10[X], 87] + 5]
  type Log12[X <: Int] = Write[Log11[X], 31, (-6)]
  type MutateArr[L <: WriteLog, K <: Int] <: ColRes[Int, WriteLog] = Tuple1[(Read[L, 94] + Read[L, 87]) + K] match { case Tuple1[s] => ColRes[s + (s + 5), Write[L, 43, s + 5]] }
  type PostArr[L <: WriteLog, M <: Int, Y <: Int] <: Int = Tuple1[Write[L, 48, (M + (Y * 3)) + 2]] match { case Tuple1[l2] => (Read[l2, 48] + Read[l2, 43]) + (Read[l2, 108] * 2) }
  type MainOpen[X <: Int, Y <: Int] <: Int = MutateArr[Log12[X], X] match { case ColRes[u, l1] => PostArr[l1, LibV1[u], Y] }
  val check0 = summon[MainOpen[2, (-6)] =:= (-72)]
  val check1 = summon[MainOpen[2, (-3)] =:= (-63)]
  val check2 = summon[MainOpen[2, 14] =:= (-12)]
