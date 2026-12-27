package arfatect.mut.oh.M3_mutable_array

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0156_OpenHolesRTLO:
  type LibV1[U <: Int] = ((SafeMod[((U * 3) + 1), 7] * 2) + (-3))
  type SparseLog = Write[InitCol[8, 512], 455, 25]
  type PostArr[L <: WriteLog, M <: Int, Y <: Int] <: Int = Tuple1[Write[L, 159, (M + (Y * 2)) + 6]] match { case Tuple1[l2] => (Read[l2, 159] + Read[l2, 455]) + (Read[l2, 185] * 2) }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = PostArr[SparseLog, Lib[45], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, (-2)] =:= 46]
  val rtloCheck1 = summon[Rtlo[LibV1, 5] =:= 60]
  val rtloCheck2 = summon[Rtlo[LibV1, 7] =:= 64]
