package arfatect.mut.oh.M3_mutable_array

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0184_OpenHolesRTLO:
  type LibV1[U <: Int] <: Int = (U > (-5)) match { case true => ((U * (-2)) - 7); case false => ((U * 2) + 8) }
  type SparseLog = Write[InitCol[(-3), 512], 111, 30]
  type PostArr[L <: WriteLog, M <: Int, Y <: Int] <: Int = Tuple1[Write[L, 84, (M + (Y * 3)) + (-3)]] match { case Tuple1[l2] => (Read[l2, 84] + Read[l2, 111]) + (Read[l2, 135] * 1) }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = PostArr[SparseLog, Lib[55], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, 2] =:= (-87)]
  val rtloCheck1 = summon[Rtlo[LibV1, 3] =:= (-84)]
  val rtloCheck2 = summon[Rtlo[LibV1, 9] =:= (-66)]
