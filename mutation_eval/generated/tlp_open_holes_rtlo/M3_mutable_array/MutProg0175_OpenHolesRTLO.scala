package arfatect.mut.oh.M3_mutable_array

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0175_OpenHolesRTLO:
  type LibV1[U <: Int] = (SafeDiv[((U + 7) * 3), 2] - 6)
  type SparseLog = Write[InitCol[(-1), 128], 3, 40]
  type PostArr[L <: WriteLog, M <: Int, Y <: Int] <: Int = Tuple1[Write[L, 91, (M + (Y * (-2))) + (-3)]] match { case Tuple1[l2] => (Read[l2, 91] + Read[l2, 3]) + (Read[l2, 65] * 2) }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = PostArr[SparseLog, Lib[76], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, (-8)] =:= 169]
  val rtloCheck1 = summon[Rtlo[LibV1, 5] =:= 143]
  val rtloCheck2 = summon[Rtlo[LibV1, 13] =:= 127]
