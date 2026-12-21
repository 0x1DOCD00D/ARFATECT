package arfatect.mut.oh.M3_mutable_array

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0192_OpenHolesRTLO:
  type LibV1[U <: Int] <: Int = (U < (-2)) match { case true => (U + 6); case false => ((U < 16) match { case true => ((U * 3) - 8); case false => (SafeDiv[U, 4] + 9) }) }
  type SparseLog = Write[InitCol[(-2), 512], 88, 32]
  type PostArr[L <: WriteLog, M <: Int, Y <: Int] <: Int = Tuple1[Write[L, 92, (M + (Y * 3)) + 4]] match { case Tuple1[l2] => (Read[l2, 92] + Read[l2, 88]) + (Read[l2, 399] * 1) }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = PostArr[SparseLog, Lib[60], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, (-4)] =:= 46]
  val rtloCheck1 = summon[Rtlo[LibV1, (-3)] =:= 49]
  val rtloCheck2 = summon[Rtlo[LibV1, 12] =:= 94]
