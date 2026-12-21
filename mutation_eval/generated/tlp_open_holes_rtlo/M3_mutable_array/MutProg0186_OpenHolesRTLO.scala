package arfatect.mut.oh.M3_mutable_array

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0186_OpenHolesRTLO:
  type LibV1[U <: Int] = (SafeDiv[((U + 13) * 5), 3] - 4)
  type SparseLog = Write[InitCol[(-3), 32], 29, 36]
  type PostArr[L <: WriteLog, M <: Int, Y <: Int] <: Int = Tuple1[Write[L, 18, (M + (Y * 2)) + 9]] match { case Tuple1[l2] => (Read[l2, 18] + Read[l2, 29]) + (Read[l2, 9] * 1) }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = PostArr[SparseLog, Lib[67], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, (-1)] =:= 169]
  val rtloCheck1 = summon[Rtlo[LibV1, 2] =:= 175]
  val rtloCheck2 = summon[Rtlo[LibV1, 6] =:= 183]
