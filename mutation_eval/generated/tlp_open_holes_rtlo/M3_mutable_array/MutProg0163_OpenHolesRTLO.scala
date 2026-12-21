package arfatect.mut.oh.M3_mutable_array

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0163_OpenHolesRTLO:
  type LibV1[U <: Int] = (SafeDiv[((U + 9) * 3), 2] - 4)
  type SparseLog = Write[InitCol[8, 128], 119, 23]
  type PostArr[L <: WriteLog, M <: Int, Y <: Int] <: Int = Tuple1[Write[L, 90, (M + (Y * 2)) + 7]] match { case Tuple1[l2] => (Read[l2, 90] + Read[l2, 119]) + (Read[l2, 63] * 2) }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = PostArr[SparseLog, Lib[43], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, (-7)] =:= 106]
  val rtloCheck1 = summon[Rtlo[LibV1, 11] =:= 142]
  val rtloCheck2 = summon[Rtlo[LibV1, 12] =:= 144]
