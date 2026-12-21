package arfatect.mut.oh.M3_mutable_array

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0155_OpenHolesRTLO:
  type LibV1[U <: Int] <: Int = (U < 6) match { case true => (U + 7); case false => ((U < 19) match { case true => ((U * 2) - 4); case false => (SafeDiv[U, 3] + 9) }) }
  type SparseLog = Write[InitCol[4, 128], 112, 48]
  type PostArr[L <: WriteLog, M <: Int, Y <: Int] <: Int = Tuple1[Write[L, 3, (M + (Y * (-2))) + (-3)]] match { case Tuple1[l2] => (Read[l2, 3] + Read[l2, 112]) + (Read[l2, 63] * 1) }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = PostArr[SparseLog, Lib[95], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, (-2)] =:= 93]
  val rtloCheck1 = summon[Rtlo[LibV1, 5] =:= 79]
  val rtloCheck2 = summon[Rtlo[LibV1, 12] =:= 65]
