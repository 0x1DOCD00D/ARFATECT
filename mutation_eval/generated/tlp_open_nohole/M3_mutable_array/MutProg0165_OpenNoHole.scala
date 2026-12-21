package arfatect.mut.onh.M3_mutable_array

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0165_OpenNoHole:
  type LibV1[U <: Int] = ((SafeMod[((U * 3) + 7), 5] * 2) + (-5))
  type Log0 = InitCol[8, 1000]
  type Log1[X <: Int] = Write[Log0, 966, (X * 2) + 7]
  type Log2[X <: Int] = Write[Log1[X], 995, 0]
  type Log3[X <: Int] = Write[Log2[X], 416, X + 6]
  type Log4[X <: Int] = Write[Log3[X], 966, Read[Log3[X], 995] + 1]
  type Log5[X <: Int] = Write[Log4[X], 995, Read[Log4[X], 416] + 2]
  type Log6[X <: Int] = Write[Log5[X], 568, (-4)]
  type Log7[X <: Int] = Write[Log6[X], 743, (-9)]
  type Log8[X <: Int] = Write[Log7[X], 995, Read[Log7[X], 416] + 1]
  type Log9[X <: Int] = Write[Log8[X], 201, (-2)]
  type Log10[X <: Int] = Write[Log9[X], 410, 3]
  type Log11[X <: Int] = Write[Log10[X], 995, Read[Log10[X], 416] + 4]
  type MutateArr[L <: WriteLog, K <: Int] <: ColRes[Int, WriteLog] = Tuple1[(Read[L, 966] + Read[L, 416]) + K] match { case Tuple1[s] => ColRes[s + (s + 3), Write[L, 995, s + 3]] }
  type PostArr[L <: WriteLog, M <: Int, Y <: Int] <: Int = Tuple1[Write[L, 123, (M + (Y * (-2))) + 6]] match { case Tuple1[l2] => (Read[l2, 123] + Read[l2, 995]) + (Read[l2, 949] * 1) }
  type MainOpen[X <: Int, Y <: Int] <: Int = MutateArr[Log11[X], X] match { case ColRes[u, l1] => PostArr[l1, LibV1[u], Y] }
  val check0 = summon[MainOpen[3, (-8)] =:= 49]
  val check1 = summon[MainOpen[3, (-3)] =:= 39]
  val check2 = summon[MainOpen[3, 6] =:= 21]
