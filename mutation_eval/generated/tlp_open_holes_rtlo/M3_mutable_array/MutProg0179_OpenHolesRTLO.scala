package arfatect.mut.oh.M3_mutable_array

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0179_OpenHolesRTLO:
  type LibV1[U <: Int] = (SafeDiv[((U + 12) * 5), 3] - (-2))
  type SparseLog = Write[InitCol[7, 128], 54, 36]
  type PostArr[L <: WriteLog, M <: Int, Y <: Int] <: Int = Tuple1[Write[L, 32, (M + (Y * (-2))) + 7]] match { case Tuple1[l2] => (Read[l2, 32] + Read[l2, 54]) + (Read[l2, 39] * 2) }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = PostArr[SparseLog, Lib[71], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, (-7)] =:= 211]
  val rtloCheck1 = summon[Rtlo[LibV1, (-3)] =:= 203]
  val rtloCheck2 = summon[Rtlo[LibV1, 0] =:= 197]
