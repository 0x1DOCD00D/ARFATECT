package arfatect.mut.oh.M3_mutable_array

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0188_OpenHolesRTLO:
  type LibV1[U <: Int] = ((SafeMod[((U * 2) + 10), 11] * 4) + 6)
  type SparseLog = Write[InitCol[4, 512], 0, 33]
  type PostArr[L <: WriteLog, M <: Int, Y <: Int] <: Int = Tuple1[Write[L, 510, (M + (Y * 3)) + 6]] match { case Tuple1[l2] => (Read[l2, 510] + Read[l2, 0]) + (Read[l2, 161] * 2) }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = PostArr[SparseLog, Lib[65], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, (-8)] =:= 61]
  val rtloCheck1 = summon[Rtlo[LibV1, 8] =:= 109]
  val rtloCheck2 = summon[Rtlo[LibV1, 11] =:= 118]
