package arfatect.mut.oh.M3_mutable_array

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0167_OpenHolesRTLO:
  type LibV1[U <: Int] = (SafeDiv[((U + 2) * 5), 3] - 4)
  type SparseLog = Write[InitCol[8, 128], 93, 28]
  type PostArr[L <: WriteLog, M <: Int, Y <: Int] <: Int = Tuple1[Write[L, 124, (M + (Y * (-2))) + 2]] match { case Tuple1[l2] => (Read[l2, 124] + Read[l2, 93]) + (Read[l2, 99] * 1) }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = PostArr[SparseLog, Lib[53], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, (-7)] =:= 139]
  val rtloCheck1 = summon[Rtlo[LibV1, 12] =:= 101]
  val rtloCheck2 = summon[Rtlo[LibV1, 14] =:= 97]
