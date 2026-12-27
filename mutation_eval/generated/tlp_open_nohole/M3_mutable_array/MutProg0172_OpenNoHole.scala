package arfatect.mut.onh.M3_mutable_array

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0172_OpenNoHole:
  type LibV1[U <: Int] <: Int = (U < (-4)) match { case true => (U + 8); case false => ((U < 9) match { case true => ((U * 3) - 1); case false => (SafeDiv[U, 3] + 6) }) }
  type Log0 = InitCol[(-4), 512]
  type Log1[X <: Int] = Write[Log0, 13, (X * 2) + 5]
  type Log2[X <: Int] = Write[Log1[X], 413, 9]
  type Log3[X <: Int] = Write[Log2[X], 152, X + 7]
  type Log4[X <: Int] = Write[Log3[X], 13, Read[Log3[X], 413] + 2]
  type Log5[X <: Int] = Write[Log4[X], 413, Read[Log4[X], 152] + 5]
  type Log6[X <: Int] = Write[Log5[X], 225, 2]
  type Log7[X <: Int] = Write[Log6[X], 232, 18]
  type Log8[X <: Int] = Write[Log7[X], 413, Read[Log7[X], 152] + 5]
  type Log9[X <: Int] = Write[Log8[X], 460, 7]
  type MutateArr[L <: WriteLog, K <: Int] <: ColRes[Int, WriteLog] = Tuple1[(Read[L, 13] + Read[L, 152]) + K] match { case Tuple1[s] => ColRes[s + (s + 7), Write[L, 413, s + 7]] }
  type PostArr[L <: WriteLog, M <: Int, Y <: Int] <: Int = Tuple1[Write[L, 255, (M + (Y * 2)) + 4]] match { case Tuple1[l2] => (Read[l2, 255] + Read[l2, 413]) + (Read[l2, 30] * 1) }
  type MainOpen[X <: Int, Y <: Int] <: Int = MutateArr[Log9[X], X] match { case ColRes[u, l1] => PostArr[l1, LibV1[u], Y] }
  val check0 = summon[MainOpen[10, 7] =:= 92]
  val check1 = summon[MainOpen[10, 9] =:= 96]
  val check2 = summon[MainOpen[10, 13] =:= 104]
