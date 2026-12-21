package arfatect.mut.oh.M3_mutable_array

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0198_OpenHolesRTLO:
  type LibV1[U <: Int] <: Int = (U < 2) match { case true => (U + 7); case false => ((U < 17) match { case true => ((U * 2) - 3); case false => (SafeDiv[U, 2] + 13) }) }
  type SparseLog = Write[InitCol[(-1), 32], 9, 28]
  type PostArr[L <: WriteLog, M <: Int, Y <: Int] <: Int = Tuple1[Write[L, 26, (M + (Y * 3)) + 6]] match { case Tuple1[l2] => (Read[l2, 26] + Read[l2, 9]) + (Read[l2, 20] * 2) }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = PostArr[SparseLog, Lib[55], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, 3] =:= 81]
  val rtloCheck1 = summon[Rtlo[LibV1, 7] =:= 93]
  val rtloCheck2 = summon[Rtlo[LibV1, 11] =:= 105]
