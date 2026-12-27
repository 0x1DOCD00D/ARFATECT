package arfatect.mut.oh.M3_mutable_array

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0181_OpenHolesRTLO:
  type LibV1[U <: Int] = (SafeDiv[((U + 9) * 5), 3] - (-4))
  type SparseLog = Write[InitCol[7, 1000], 723, 23]
  type PostArr[L <: WriteLog, M <: Int, Y <: Int] <: Int = Tuple1[Write[L, 15, (M + (Y * (-2))) + (-1)]] match { case Tuple1[l2] => (Read[l2, 15] + Read[l2, 723]) + (Read[l2, 820] * 2) }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = PostArr[SparseLog, Lib[38], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, (-2)] =:= 122]
  val rtloCheck1 = summon[Rtlo[LibV1, 8] =:= 102]
  val rtloCheck2 = summon[Rtlo[LibV1, 10] =:= 98]
