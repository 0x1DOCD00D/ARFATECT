package arfatect.mut.oh.M3_mutable_array

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0194_OpenHolesRTLO:
  type LibV1[U <: Int] <: Int = (U > 7) match { case true => ((U * 2) - 12); case false => ((U * 2) + 4) }
  type SparseLog = Write[InitCol[1, 32], 16, 32]
  type PostArr[L <: WriteLog, M <: Int, Y <: Int] <: Int = Tuple1[Write[L, 18, (M + (Y * 2)) + 5]] match { case Tuple1[l2] => (Read[l2, 18] + Read[l2, 16]) + (Read[l2, 23] * 1) }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = PostArr[SparseLog, Lib[59], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, (-5)] =:= 134]
  val rtloCheck1 = summon[Rtlo[LibV1, 9] =:= 162]
  val rtloCheck2 = summon[Rtlo[LibV1, 15] =:= 174]
