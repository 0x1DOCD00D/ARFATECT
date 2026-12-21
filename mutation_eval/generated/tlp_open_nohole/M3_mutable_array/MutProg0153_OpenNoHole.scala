package arfatect.mut.onh.M3_mutable_array

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0153_OpenNoHole:
  type LibV1[U <: Int] <: Int = (U > 6) match { case true => ((U * 3) - 13); case false => ((U * 2) + 6) }
  type Log0 = InitCol[(-1), 1000]
  type Log1[X <: Int] = Write[Log0, 640, (X * 3) + 7]
  type Log2[X <: Int] = Write[Log1[X], 266, 8]
  type Log3[X <: Int] = Write[Log2[X], 86, X + 8]
  type Log4[X <: Int] = Write[Log3[X], 640, Read[Log3[X], 266] + 5]
  type Log5[X <: Int] = Write[Log4[X], 266, Read[Log4[X], 86] + 1]
  type Log6[X <: Int] = Write[Log5[X], 893, 19]
  type Log7[X <: Int] = Write[Log6[X], 475, 10]
  type Log8[X <: Int] = Write[Log7[X], 266, Read[Log7[X], 86] + 1]
  type Log9[X <: Int] = Write[Log8[X], 110, (-9)]
  type Log10[X <: Int] = Write[Log9[X], 995, 11]
  type Log11[X <: Int] = Write[Log10[X], 266, Read[Log10[X], 86] + 1]
  type MutateArr[L <: WriteLog, K <: Int] <: ColRes[Int, WriteLog] = Tuple1[(Read[L, 640] + Read[L, 86]) + K] match { case Tuple1[s] => ColRes[s + (s + 1), Write[L, 266, s + 1]] }
  type PostArr[L <: WriteLog, M <: Int, Y <: Int] <: Int = Tuple1[Write[L, 932, (M + (Y * (-2))) + 3]] match { case Tuple1[l2] => (Read[l2, 932] + Read[l2, 266]) + (Read[l2, 240] * 2) }
  type MainOpen[X <: Int, Y <: Int] <: Int = MutateArr[Log11[X], X] match { case ColRes[u, l1] => PostArr[l1, LibV1[u], Y] }
  val check0 = summon[MainOpen[4, (-3)] =:= 201]
  val check1 = summon[MainOpen[4, 8] =:= 179]
  val check2 = summon[MainOpen[4, 14] =:= 167]
