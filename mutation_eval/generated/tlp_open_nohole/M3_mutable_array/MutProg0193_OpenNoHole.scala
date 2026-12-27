package arfatect.mut.onh.M3_mutable_array

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0193_OpenNoHole:
  type LibV1[U <: Int] <: Int = (U > 25) match { case true => ((U * (-2)) - 5); case false => ((U * 1) + 6) }
  type Log0 = InitCol[2, 1000]
  type Log1[X <: Int] = Write[Log0, 247, (X * 2) + 6]
  type Log2[X <: Int] = Write[Log1[X], 989, 1]
  type Log3[X <: Int] = Write[Log2[X], 535, X + 3]
  type Log4[X <: Int] = Write[Log3[X], 247, Read[Log3[X], 989] + 6]
  type Log5[X <: Int] = Write[Log4[X], 989, Read[Log4[X], 535] + 4]
  type Log6[X <: Int] = Write[Log5[X], 127, (-4)]
  type Log7[X <: Int] = Write[Log6[X], 909, 13]
  type Log8[X <: Int] = Write[Log7[X], 989, Read[Log7[X], 535] + 1]
  type Log9[X <: Int] = Write[Log8[X], 506, 15]
  type MutateArr[L <: WriteLog, K <: Int] <: ColRes[Int, WriteLog] = Tuple1[(Read[L, 247] + Read[L, 535]) + K] match { case Tuple1[s] => ColRes[s + (s + 3), Write[L, 989, s + 3]] }
  type PostArr[L <: WriteLog, M <: Int, Y <: Int] <: Int = Tuple1[Write[L, 282, (M + (Y * (-2))) + (-1)]] match { case Tuple1[l2] => (Read[l2, 282] + Read[l2, 989]) + (Read[l2, 246] * 2) }
  type MainOpen[X <: Int, Y <: Int] <: Int = MutateArr[Log9[X], X] match { case ColRes[u, l1] => PostArr[l1, LibV1[u], Y] }
  val check0 = summon[MainOpen[5, (-1)] =:= (-63)]
  val check1 = summon[MainOpen[5, 4] =:= (-73)]
  val check2 = summon[MainOpen[5, 12] =:= (-89)]
