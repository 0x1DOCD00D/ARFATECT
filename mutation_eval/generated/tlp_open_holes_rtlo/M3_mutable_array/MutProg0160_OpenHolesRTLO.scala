package arfatect.mut.oh.M3_mutable_array

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0160_OpenHolesRTLO:
  type LibV1[U <: Int] <: Int = (U > 20) match { case true => ((U * (-2)) - 7); case false => ((U * 3) + 3) }
  type SparseLog = Write[InitCol[7, 512], 369, 56]
  type PostArr[L <: WriteLog, M <: Int, Y <: Int] <: Int = Tuple1[Write[L, 441, (M + (Y * (-2))) + 9]] match { case Tuple1[l2] => (Read[l2, 441] + Read[l2, 369]) + (Read[l2, 137] * 1) }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = PostArr[SparseLog, Lib[106], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, (-3)] =:= (-141)]
  val rtloCheck1 = summon[Rtlo[LibV1, 8] =:= (-163)]
  val rtloCheck2 = summon[Rtlo[LibV1, 13] =:= (-173)]
