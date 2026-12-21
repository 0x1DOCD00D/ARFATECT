package arfatect.mut.oh.M3_mutable_array

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0197_OpenHolesRTLO:
  type LibV1[U <: Int] = (SafeDiv[((U + 7) * 5), 3] - 9)
  type SparseLog = Write[InitCol[9, 1000], 704, 41]
  type PostArr[L <: WriteLog, M <: Int, Y <: Int] <: Int = Tuple1[Write[L, 374, (M + (Y * 3)) + (-1)]] match { case Tuple1[l2] => (Read[l2, 374] + Read[l2, 704]) + (Read[l2, 265] * 1) }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = PostArr[SparseLog, Lib[79], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, (-2)] =:= 177]
  val rtloCheck1 = summon[Rtlo[LibV1, 3] =:= 192]
  val rtloCheck2 = summon[Rtlo[LibV1, 5] =:= 198]
