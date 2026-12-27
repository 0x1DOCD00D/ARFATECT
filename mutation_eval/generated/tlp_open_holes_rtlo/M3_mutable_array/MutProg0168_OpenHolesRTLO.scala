package arfatect.mut.oh.M3_mutable_array

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0168_OpenHolesRTLO:
  type LibV1[U <: Int] = (SafeDiv[((U + 14) * 4), 3] - (-5))
  type SparseLog = Write[InitCol[8, 512], 437, 24]
  type PostArr[L <: WriteLog, M <: Int, Y <: Int] <: Int = Tuple1[Write[L, 278, (M + (Y * 2)) + 3]] match { case Tuple1[l2] => (Read[l2, 278] + Read[l2, 437]) + (Read[l2, 340] * 1) }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = PostArr[SparseLog, Lib[45], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, 1] =:= 120]
  val rtloCheck1 = summon[Rtlo[LibV1, 4] =:= 126]
  val rtloCheck2 = summon[Rtlo[LibV1, 12] =:= 142]
