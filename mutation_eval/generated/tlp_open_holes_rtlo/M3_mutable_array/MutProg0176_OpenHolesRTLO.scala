package arfatect.mut.oh.M3_mutable_array

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0176_OpenHolesRTLO:
  type LibV1[U <: Int] <: Int = (U > 22) match { case true => ((U * 3) - 1); case false => ((U * 2) + 5) }
  type SparseLog = Write[InitCol[(-2), 512], 200, 36]
  type PostArr[L <: WriteLog, M <: Int, Y <: Int] <: Int = Tuple1[Write[L, 346, (M + (Y * 2)) + 9]] match { case Tuple1[l2] => (Read[l2, 346] + Read[l2, 200]) + (Read[l2, 334] * 1) }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = PostArr[SparseLog, Lib[66], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, 8] =:= 256]
  val rtloCheck1 = summon[Rtlo[LibV1, 10] =:= 260]
  val rtloCheck2 = summon[Rtlo[LibV1, 11] =:= 262]
