package arfatect.mut.onh.M3_mutable_array

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0157_OpenNoHole:
  type LibV1[U <: Int] = ((SafeMod[((U * 2) + 10), 9] * 4) + (-5))
  type Log0 = InitCol[(-3), 1000]
  type Log1[X <: Int] = Write[Log0, 423, (X * 2) + 7]
  type Log2[X <: Int] = Write[Log1[X], 603, 13]
  type Log3[X <: Int] = Write[Log2[X], 473, X + 4]
  type Log4[X <: Int] = Write[Log3[X], 423, Read[Log3[X], 603] + 1]
  type Log5[X <: Int] = Write[Log4[X], 603, Read[Log4[X], 473] + 2]
  type Log6[X <: Int] = Write[Log5[X], 598, (-4)]
  type Log7[X <: Int] = Write[Log6[X], 710, 2]
  type Log8[X <: Int] = Write[Log7[X], 603, Read[Log7[X], 473] + 5]
  type MutateArr[L <: WriteLog, K <: Int] <: ColRes[Int, WriteLog] = Tuple1[(Read[L, 423] + Read[L, 473]) + K] match { case Tuple1[s] => ColRes[s + (s + 7), Write[L, 603, s + 7]] }
  type PostArr[L <: WriteLog, M <: Int, Y <: Int] <: Int = Tuple1[Write[L, 145, (M + (Y * 3)) + (-2)]] match { case Tuple1[l2] => (Read[l2, 145] + Read[l2, 603]) + (Read[l2, 322] * 1) }
  type MainOpen[X <: Int, Y <: Int] <: Int = MutateArr[Log8[X], X] match { case ColRes[u, l1] => PostArr[l1, LibV1[u], Y] }
  val check0 = summon[MainOpen[12, 5] =:= 66]
  val check1 = summon[MainOpen[12, 12] =:= 87]
  val check2 = summon[MainOpen[12, 15] =:= 96]
