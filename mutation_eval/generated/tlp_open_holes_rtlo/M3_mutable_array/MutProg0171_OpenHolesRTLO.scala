package arfatect.mut.oh.M3_mutable_array

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0171_OpenHolesRTLO:
  type LibV1[U <: Int] = ((SafeMod[((U * 2) + 4), 11] * 2) + 0)
  type SparseLog = Write[InitCol[(-4), 128], 70, 27]
  type PostArr[L <: WriteLog, M <: Int, Y <: Int] <: Int = Tuple1[Write[L, 19, (M + (Y * (-2))) + (-3)]] match { case Tuple1[l2] => (Read[l2, 19] + Read[l2, 70]) + (Read[l2, 38] * 1) }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = PostArr[SparseLog, Lib[46], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, (-2)] =:= 40]
  val rtloCheck1 = summon[Rtlo[LibV1, 5] =:= 26]
  val rtloCheck2 = summon[Rtlo[LibV1, 11] =:= 14]
