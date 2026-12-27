package arfatect.mut.oh.M3_mutable_array

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0187_OpenHolesRTLO:
  type LibV1[U <: Int] <: Int = (U < 2) match { case true => (U + 5); case false => ((U < 20) match { case true => ((U * 2) - 4); case false => (SafeDiv[U, 3] + 13) }) }
  type SparseLog = Write[InitCol[9, 128], 58, 20]
  type PostArr[L <: WriteLog, M <: Int, Y <: Int] <: Int = Tuple1[Write[L, 9, (M + (Y * 2)) + 4]] match { case Tuple1[l2] => (Read[l2, 9] + Read[l2, 58]) + (Read[l2, 29] * 2) }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = PostArr[SparseLog, Lib[36], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, 0] =:= 67]
  val rtloCheck1 = summon[Rtlo[LibV1, 3] =:= 73]
  val rtloCheck2 = summon[Rtlo[LibV1, 8] =:= 83]
