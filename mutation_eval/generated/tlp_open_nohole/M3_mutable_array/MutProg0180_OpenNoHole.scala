package arfatect.mut.onh.M3_mutable_array

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0180_OpenNoHole:
  type LibV1[U <: Int] <: Int = (U > 22) match { case true => ((U * 3) - 12); case false => ((U * 2) + 1) }
  type Log0 = InitCol[4, 512]
  type Log1[X <: Int] = Write[Log0, 170, (X * 3) + 7]
  type Log2[X <: Int] = Write[Log1[X], 62, 6]
  type Log3[X <: Int] = Write[Log2[X], 343, X + 8]
  type Log4[X <: Int] = Write[Log3[X], 170, Read[Log3[X], 62] + 5]
  type Log5[X <: Int] = Write[Log4[X], 62, Read[Log4[X], 343] + 5]
  type Log6[X <: Int] = Write[Log5[X], 264, (-7)]
  type Log7[X <: Int] = Write[Log6[X], 487, 4]
  type Log8[X <: Int] = Write[Log7[X], 62, Read[Log7[X], 343] + 4]
  type Log9[X <: Int] = Write[Log8[X], 457, 8]
  type MutateArr[L <: WriteLog, K <: Int] <: ColRes[Int, WriteLog] = Tuple1[(Read[L, 170] + Read[L, 343]) + K] match { case Tuple1[s] => ColRes[s + (s + 5), Write[L, 62, s + 5]] }
  type PostArr[L <: WriteLog, M <: Int, Y <: Int] <: Int = Tuple1[Write[L, 81, (M + (Y * 2)) + 1]] match { case Tuple1[l2] => (Read[l2, 81] + Read[l2, 62]) + (Read[l2, 236] * 1) }
  type MainOpen[X <: Int, Y <: Int] <: Int = MutateArr[Log9[X], X] match { case ColRes[u, l1] => PostArr[l1, LibV1[u], Y] }
  val check0 = summon[MainOpen[6, (-8)] =:= 214]
  val check1 = summon[MainOpen[6, 7] =:= 244]
  val check2 = summon[MainOpen[6, 14] =:= 258]
