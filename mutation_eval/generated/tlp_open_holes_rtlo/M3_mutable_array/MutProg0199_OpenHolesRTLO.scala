package arfatect.mut.oh.M3_mutable_array

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0199_OpenHolesRTLO:
  type LibV1[U <: Int] = ((SafeMod[((U * 5) + 5), 11] * 2) + 5)
  type SparseLog = Write[InitCol[8, 128], 21, 30]
  type PostArr[L <: WriteLog, M <: Int, Y <: Int] <: Int = Tuple1[Write[L, 126, (M + (Y * (-2))) + (-5)]] match { case Tuple1[l2] => (Read[l2, 126] + Read[l2, 21]) + (Read[l2, 22] * 2) }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = PostArr[SparseLog, Lib[57], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, (-2)] =:= 58]
  val rtloCheck1 = summon[Rtlo[LibV1, (-1)] =:= 56]
  val rtloCheck2 = summon[Rtlo[LibV1, 6] =:= 42]
