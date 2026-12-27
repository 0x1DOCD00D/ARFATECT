package arfatect.mut.oh.M3_mutable_array

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0182_OpenHolesRTLO:
  type LibV1[U <: Int] = (SafeDiv[((U + 12) * 3), 2] - 5)
  type SparseLog = Write[InitCol[2, 32], 11, 38]
  type PostArr[L <: WriteLog, M <: Int, Y <: Int] <: Int = Tuple1[Write[L, 30, (M + (Y * 2)) + 7]] match { case Tuple1[l2] => (Read[l2, 30] + Read[l2, 11]) + (Read[l2, 15] * 2) }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = PostArr[SparseLog, Lib[72], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, (-4)] =:= 162]
  val rtloCheck1 = summon[Rtlo[LibV1, 4] =:= 178]
  val rtloCheck2 = summon[Rtlo[LibV1, 6] =:= 182]
