package arfatect.mut.onh.M3_mutable_array

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0189_OpenNoHole:
  type LibV1[U <: Int] <: Int = (U < 0) match { case true => (U + 2); case false => ((U < 14) match { case true => ((U * 3) - 2); case false => (SafeDiv[U, 4] + 10) }) }
  type Log0 = InitCol[5, 1000]
  type Log1[X <: Int] = Write[Log0, 783, (X * 2) + 5]
  type Log2[X <: Int] = Write[Log1[X], 980, (-2)]
  type Log3[X <: Int] = Write[Log2[X], 218, X + 2]
  type Log4[X <: Int] = Write[Log3[X], 783, Read[Log3[X], 980] + 1]
  type Log5[X <: Int] = Write[Log4[X], 980, Read[Log4[X], 218] + 5]
  type Log6[X <: Int] = Write[Log5[X], 913, 11]
  type Log7[X <: Int] = Write[Log6[X], 457, 18]
  type Log8[X <: Int] = Write[Log7[X], 980, Read[Log7[X], 218] + 5]
  type Log9[X <: Int] = Write[Log8[X], 995, 19]
  type Log10[X <: Int] = Write[Log9[X], 239, 4]
  type MutateArr[L <: WriteLog, K <: Int] <: ColRes[Int, WriteLog] = Tuple1[(Read[L, 783] + Read[L, 218]) + K] match { case Tuple1[s] => ColRes[s + (s + 7), Write[L, 980, s + 7]] }
  type PostArr[L <: WriteLog, M <: Int, Y <: Int] <: Int = Tuple1[Write[L, 763, (M + (Y * 3)) + (-4)]] match { case Tuple1[l2] => (Read[l2, 763] + Read[l2, 980]) + (Read[l2, 307] * 1) }
  type MainOpen[X <: Int, Y <: Int] <: Int = MutateArr[Log10[X], X] match { case ColRes[u, l1] => PostArr[l1, LibV1[u], Y] }
  val check0 = summon[MainOpen[12, (-3)] =:= 48]
  val check1 = summon[MainOpen[12, 9] =:= 84]
  val check2 = summon[MainOpen[12, 11] =:= 90]
