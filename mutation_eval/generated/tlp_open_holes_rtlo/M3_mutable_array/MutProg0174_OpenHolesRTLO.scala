package arfatect.mut.oh.M3_mutable_array

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0174_OpenHolesRTLO:
  type LibV1[U <: Int] <: Int = (U < (-2)) match { case true => (U + 2); case false => ((U < 6) match { case true => ((U * 3) - 8); case false => (SafeDiv[U, 4] + 11) }) }
  type SparseLog = Write[InitCol[6, 32], 4, 52]
  type PostArr[L <: WriteLog, M <: Int, Y <: Int] <: Int = Tuple1[Write[L, 31, (M + (Y * (-2))) + 8]] match { case Tuple1[l2] => (Read[l2, 31] + Read[l2, 4]) + (Read[l2, 19] * 2) }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = PostArr[SparseLog, Lib[96], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, (-8)] =:= 123]
  val rtloCheck1 = summon[Rtlo[LibV1, (-5)] =:= 117]
  val rtloCheck2 = summon[Rtlo[LibV1, 1] =:= 105]
