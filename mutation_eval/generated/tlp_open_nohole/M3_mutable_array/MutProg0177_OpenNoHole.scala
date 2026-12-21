package arfatect.mut.onh.M3_mutable_array

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0177_OpenNoHole:
  type LibV1[U <: Int] <: Int = (U < (-3)) match { case true => (U + 3); case false => ((U < 2) match { case true => ((U * 3) - 2); case false => (SafeDiv[U, 4] + 5) }) }
  type Log0 = InitCol[(-4), 1000]
  type Log1[X <: Int] = Write[Log0, 74, (X * 3) + 6]
  type Log2[X <: Int] = Write[Log1[X], 792, (-4)]
  type Log3[X <: Int] = Write[Log2[X], 298, X + 7]
  type Log4[X <: Int] = Write[Log3[X], 74, Read[Log3[X], 792] + 6]
  type Log5[X <: Int] = Write[Log4[X], 792, Read[Log4[X], 298] + 5]
  type Log6[X <: Int] = Write[Log5[X], 159, 19]
  type Log7[X <: Int] = Write[Log6[X], 398, 14]
  type Log8[X <: Int] = Write[Log7[X], 792, Read[Log7[X], 298] + 4]
  type Log9[X <: Int] = Write[Log8[X], 500, 6]
  type Log10[X <: Int] = Write[Log9[X], 455, (-4)]
  type Log11[X <: Int] = Write[Log10[X], 792, Read[Log10[X], 298] + 3]
  type Log12[X <: Int] = Write[Log11[X], 626, 12]
  type Log13[X <: Int] = Write[Log12[X], 216, 0]
  type MutateArr[L <: WriteLog, K <: Int] <: ColRes[Int, WriteLog] = Tuple1[(Read[L, 74] + Read[L, 298]) + K] match { case Tuple1[s] => ColRes[s + (s + 6), Write[L, 792, s + 6]] }
  type PostArr[L <: WriteLog, M <: Int, Y <: Int] <: Int = Tuple1[Write[L, 40, (M + (Y * (-2))) + (-5)]] match { case Tuple1[l2] => (Read[l2, 40] + Read[l2, 792]) + (Read[l2, 330] * 1) }
  type MainOpen[X <: Int, Y <: Int] <: Int = MutateArr[Log13[X], X] match { case ColRes[u, l1] => PostArr[l1, LibV1[u], Y] }
  val check0 = summon[MainOpen[3, (-6)] =:= 38]
  val check1 = summon[MainOpen[3, 3] =:= 20]
  val check2 = summon[MainOpen[3, 13] =:= 0]
