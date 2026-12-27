package arfatect.mut.oh.M3_mutable_array

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0191_OpenHolesRTLO:
  type LibV1[U <: Int] = (SafeDiv[((U + 12) * 5), 2] - (-4))
  type SparseLog = Write[InitCol[1, 128], 26, 24]
  type PostArr[L <: WriteLog, M <: Int, Y <: Int] <: Int = Tuple1[Write[L, 39, (M + (Y * 2)) + 9]] match { case Tuple1[l2] => (Read[l2, 39] + Read[l2, 26]) + (Read[l2, 14] * 2) }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = PostArr[SparseLog, Lib[42], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, (-2)] =:= 170]
  val rtloCheck1 = summon[Rtlo[LibV1, 7] =:= 188]
  val rtloCheck2 = summon[Rtlo[LibV1, 11] =:= 196]
