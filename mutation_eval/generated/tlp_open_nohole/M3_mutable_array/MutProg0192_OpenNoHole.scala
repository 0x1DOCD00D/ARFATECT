package arfatect.mut.onh.M3_mutable_array

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0192_OpenNoHole:
  type LibV1[U <: Int] <: Int = (U < (-2)) match { case true => (U + 6); case false => ((U < 16) match { case true => ((U * 3) - 8); case false => (SafeDiv[U, 4] + 9) }) }
  type Log0 = InitCol[(-2), 512]
  type Log1[X <: Int] = Write[Log0, 386, (X * 2) + 5]
  type Log2[X <: Int] = Write[Log1[X], 88, (-3)]
  type Log3[X <: Int] = Write[Log2[X], 87, X + 7]
  type Log4[X <: Int] = Write[Log3[X], 386, Read[Log3[X], 88] + 2]
  type Log5[X <: Int] = Write[Log4[X], 88, Read[Log4[X], 87] + 2]
  type Log6[X <: Int] = Write[Log5[X], 251, 13]
  type Log7[X <: Int] = Write[Log6[X], 28, 1]
  type Log8[X <: Int] = Write[Log7[X], 88, Read[Log7[X], 87] + 4]
  type Log9[X <: Int] = Write[Log8[X], 213, 7]
  type Log10[X <: Int] = Write[Log9[X], 335, 8]
  type Log11[X <: Int] = Write[Log10[X], 88, Read[Log10[X], 87] + 2]
  type MutateArr[L <: WriteLog, K <: Int] <: ColRes[Int, WriteLog] = Tuple1[(Read[L, 386] + Read[L, 87]) + K] match { case Tuple1[s] => ColRes[s + (s + 4), Write[L, 88, s + 4]] }
  type PostArr[L <: WriteLog, M <: Int, Y <: Int] <: Int = Tuple1[Write[L, 92, (M + (Y * 3)) + 4]] match { case Tuple1[l2] => (Read[l2, 92] + Read[l2, 88]) + (Read[l2, 399] * 1) }
  type MainOpen[X <: Int, Y <: Int] <: Int = MutateArr[Log11[X], X] match { case ColRes[u, l1] => PostArr[l1, LibV1[u], Y] }
  val check0 = summon[MainOpen[11, (-4)] =:= 46]
  val check1 = summon[MainOpen[11, (-3)] =:= 49]
  val check2 = summon[MainOpen[11, 12] =:= 94]
