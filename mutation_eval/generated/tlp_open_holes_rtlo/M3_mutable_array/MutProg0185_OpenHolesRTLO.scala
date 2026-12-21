package arfatect.mut.oh.M3_mutable_array

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0185_OpenHolesRTLO:
  type LibV1[U <: Int] = (SafeDiv[((U + 6) * 3), 3] - 2)
  type SparseLog = Write[InitCol[9, 1000], 180, 12]
  type PostArr[L <: WriteLog, M <: Int, Y <: Int] <: Int = Tuple1[Write[L, 949, (M + (Y * (-2))) + 7]] match { case Tuple1[l2] => (Read[l2, 949] + Read[l2, 180]) + (Read[l2, 163] * 2) }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = PostArr[SparseLog, Lib[18], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, (-6)] =:= 71]
  val rtloCheck1 = summon[Rtlo[LibV1, 10] =:= 39]
  val rtloCheck2 = summon[Rtlo[LibV1, 15] =:= 29]
