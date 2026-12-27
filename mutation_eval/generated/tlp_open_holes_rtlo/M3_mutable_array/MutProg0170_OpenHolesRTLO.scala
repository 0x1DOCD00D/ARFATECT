package arfatect.mut.oh.M3_mutable_array

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0170_OpenHolesRTLO:
  type LibV1[U <: Int] = ((SafeMod[((U * 3) + 3), 11] * 2) + 6)
  type SparseLog = Write[InitCol[1, 32], 12, 45]
  type PostArr[L <: WriteLog, M <: Int, Y <: Int] <: Int = Tuple1[Write[L, 17, (M + (Y * (-2))) + (-2)]] match { case Tuple1[l2] => (Read[l2, 17] + Read[l2, 12]) + (Read[l2, 18] * 2) }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = PostArr[SparseLog, Lib[85], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, (-7)] =:= 75]
  val rtloCheck1 = summon[Rtlo[LibV1, (-1)] =:= 63]
  val rtloCheck2 = summon[Rtlo[LibV1, 13] =:= 35]
