package arfatect.mut.oh.M3_mutable_array

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0153_OpenHolesRTLO:
  type LibV1[U <: Int] <: Int = (U > 6) match { case true => ((U * 3) - 13); case false => ((U * 2) + 6) }
  type SparseLog = Write[InitCol[(-1), 1000], 266, 30]
  type PostArr[L <: WriteLog, M <: Int, Y <: Int] <: Int = Tuple1[Write[L, 932, (M + (Y * (-2))) + 3]] match { case Tuple1[l2] => (Read[l2, 932] + Read[l2, 266]) + (Read[l2, 240] * 2) }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = PostArr[SparseLog, Lib[59], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, (-3)] =:= 201]
  val rtloCheck1 = summon[Rtlo[LibV1, 8] =:= 179]
  val rtloCheck2 = summon[Rtlo[LibV1, 14] =:= 167]
