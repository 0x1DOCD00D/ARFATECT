package arfatect.mut.oh.M3_mutable_array

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0154_OpenHolesRTLO:
  type LibV1[U <: Int] <: Int = (U > 12) match { case true => ((U * 3) - 8); case false => ((U * 1) + 6) }
  type SparseLog = Write[InitCol[4, 32], 28, 48]
  type PostArr[L <: WriteLog, M <: Int, Y <: Int] <: Int = Tuple1[Write[L, 15, (M + (Y * 3)) + 3]] match { case Tuple1[l2] => (Read[l2, 15] + Read[l2, 28]) + (Read[l2, 4] * 2) }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = PostArr[SparseLog, Lib[93], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, (-7)] =:= 309]
  val rtloCheck1 = summon[Rtlo[LibV1, 6] =:= 348]
  val rtloCheck2 = summon[Rtlo[LibV1, 11] =:= 363]
