package arfatect.mut.oh.M3_mutable_array

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0195_OpenHolesRTLO:
  type LibV1[U <: Int] <: Int = (U < (-1)) match { case true => (U + 2); case false => ((U < 6) match { case true => ((U * 3) - 9); case false => (SafeDiv[U, 2] + 4) }) }
  type SparseLog = Write[InitCol[7, 128], 18, 43]
  type PostArr[L <: WriteLog, M <: Int, Y <: Int] <: Int = Tuple1[Write[L, 54, (M + (Y * 3)) + 4]] match { case Tuple1[l2] => (Read[l2, 54] + Read[l2, 18]) + (Read[l2, 80] * 1) }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = PostArr[SparseLog, Lib[85], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, (-1)] =:= 97]
  val rtloCheck1 = summon[Rtlo[LibV1, 6] =:= 118]
  val rtloCheck2 = summon[Rtlo[LibV1, 9] =:= 127]
