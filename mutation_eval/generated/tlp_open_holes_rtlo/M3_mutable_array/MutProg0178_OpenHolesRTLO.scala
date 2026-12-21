package arfatect.mut.oh.M3_mutable_array

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0178_OpenHolesRTLO:
  type LibV1[U <: Int] <: Int = (U > 10) match { case true => ((U * (-2)) - 10); case false => ((U * 2) + 4) }
  type SparseLog = Write[InitCol[8, 32], 21, 10]
  type PostArr[L <: WriteLog, M <: Int, Y <: Int] <: Int = Tuple1[Write[L, 11, (M + (Y * 2)) + (-2)]] match { case Tuple1[l2] => (Read[l2, 11] + Read[l2, 21]) + (Read[l2, 7] * 2) }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = PostArr[SparseLog, Lib[16], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, (-2)] =:= (-22)]
  val rtloCheck1 = summon[Rtlo[LibV1, 3] =:= (-12)]
  val rtloCheck2 = summon[Rtlo[LibV1, 5] =:= (-8)]
