package arfatect.mut.oh.M3_mutable_array

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0150_OpenHolesRTLO:
  type LibV1[U <: Int] <: Int = (U < 6) match { case true => (U + 7); case false => ((U < 14) match { case true => ((U * 2) - 1); case false => (SafeDiv[U, 3] + 6) }) }
  type SparseLog = Write[InitCol[7, 32], 19, 35]
  type PostArr[L <: WriteLog, M <: Int, Y <: Int] <: Int = Tuple1[Write[L, 12, (M + (Y * (-2))) + (-4)]] match { case Tuple1[l2] => (Read[l2, 12] + Read[l2, 19]) + (Read[l2, 27] * 1) }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = PostArr[SparseLog, Lib[67], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, 0] =:= 66]
  val rtloCheck1 = summon[Rtlo[LibV1, 6] =:= 54]
  val rtloCheck2 = summon[Rtlo[LibV1, 7] =:= 52]
