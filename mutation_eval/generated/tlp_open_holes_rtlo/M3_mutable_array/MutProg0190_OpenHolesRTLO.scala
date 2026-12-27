package arfatect.mut.oh.M3_mutable_array

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0190_OpenHolesRTLO:
  type LibV1[U <: Int] = (SafeDiv[((U + 3) * 5), 3] - (-5))
  type SparseLog = Write[InitCol[1, 32], 2, 43]
  type PostArr[L <: WriteLog, M <: Int, Y <: Int] <: Int = Tuple1[Write[L, 23, (M + (Y * 3)) + 9]] match { case Tuple1[l2] => (Read[l2, 23] + Read[l2, 2]) + (Read[l2, 13] * 2) }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = PostArr[SparseLog, Lib[83], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, (-8)] =:= 178]
  val rtloCheck1 = summon[Rtlo[LibV1, 5] =:= 217]
  val rtloCheck2 = summon[Rtlo[LibV1, 14] =:= 244]
