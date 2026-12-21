package arfatect.mut.oh.M3_mutable_array

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0162_OpenHolesRTLO:
  type LibV1[U <: Int] <: Int = (U < 1) match { case true => (U + 7); case false => ((U < 8) match { case true => ((U * 2) - 7); case false => (SafeDiv[U, 4] + 11) }) }
  type SparseLog = Write[InitCol[(-1), 32], 1, 41]
  type PostArr[L <: WriteLog, M <: Int, Y <: Int] <: Int = Tuple1[Write[L, 13, (M + (Y * 3)) + (-3)]] match { case Tuple1[l2] => (Read[l2, 13] + Read[l2, 1]) + (Read[l2, 18] * 2) }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = PostArr[SparseLog, Lib[77], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, 7] =:= 87]
  val rtloCheck1 = summon[Rtlo[LibV1, 12] =:= 102]
  val rtloCheck2 = summon[Rtlo[LibV1, 13] =:= 105]
