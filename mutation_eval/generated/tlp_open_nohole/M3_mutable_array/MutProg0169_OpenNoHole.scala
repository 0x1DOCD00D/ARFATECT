package arfatect.mut.onh.M3_mutable_array

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0169_OpenNoHole:
  type LibV1[U <: Int] <: Int = (U > 21) match { case true => ((U * 3) - 12); case false => ((U * 3) + 10) }
  type Log0 = InitCol[3, 1000]
  type Log1[X <: Int] = Write[Log0, 72, (X * 3) + 2]
  type Log2[X <: Int] = Write[Log1[X], 678, (-6)]
  type Log3[X <: Int] = Write[Log2[X], 510, X + 5]
  type Log4[X <: Int] = Write[Log3[X], 72, Read[Log3[X], 678] + 4]
  type Log5[X <: Int] = Write[Log4[X], 678, Read[Log4[X], 510] + 2]
  type Log6[X <: Int] = Write[Log5[X], 462, 7]
  type Log7[X <: Int] = Write[Log6[X], 366, (-3)]
  type Log8[X <: Int] = Write[Log7[X], 678, Read[Log7[X], 510] + 3]
  type Log9[X <: Int] = Write[Log8[X], 361, 15]
  type MutateArr[L <: WriteLog, K <: Int] <: ColRes[Int, WriteLog] = Tuple1[(Read[L, 72] + Read[L, 510]) + K] match { case Tuple1[s] => ColRes[s + (s + 5), Write[L, 678, s + 5]] }
  type PostArr[L <: WriteLog, M <: Int, Y <: Int] <: Int = Tuple1[Write[L, 187, (M + (Y * 3)) + 5]] match { case Tuple1[l2] => (Read[l2, 187] + Read[l2, 678]) + (Read[l2, 360] * 2) }
  type MainOpen[X <: Int, Y <: Int] <: Int = MutateArr[Log9[X], X] match { case ColRes[u, l1] => PostArr[l1, LibV1[u], Y] }
  val check0 = summon[MainOpen[1, (-4)] =:= 64]
  val check1 = summon[MainOpen[1, 6] =:= 94]
  val check2 = summon[MainOpen[1, 8] =:= 100]
