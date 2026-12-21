package arfatect.mut.oh.M3_mutable_array

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0161_OpenHolesRTLO:
  type LibV1[U <: Int] <: Int = (U < (-4)) match { case true => (U + 2); case false => ((U < 8) match { case true => ((U * 3) - 9); case false => (SafeDiv[U, 2] + 14) }) }
  type SparseLog = Write[InitCol[0, 1000], 189, 38]
  type PostArr[L <: WriteLog, M <: Int, Y <: Int] <: Int = Tuple1[Write[L, 612, (M + (Y * 3)) + 4]] match { case Tuple1[l2] => (Read[l2, 612] + Read[l2, 189]) + (Read[l2, 573] * 1) }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = PostArr[SparseLog, Lib[73], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, (-3)] =:= 83]
  val rtloCheck1 = summon[Rtlo[LibV1, (-2)] =:= 86]
  val rtloCheck2 = summon[Rtlo[LibV1, 7] =:= 113]
