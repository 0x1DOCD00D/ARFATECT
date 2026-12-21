package arfatect.mut.oh.M3_mutable_array

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0152_OpenHolesRTLO:
  type LibV1[U <: Int] <: Int = (U < 4) match { case true => (U + 3); case false => ((U < 15) match { case true => ((U * 2) - 6); case false => (SafeDiv[U, 3] + 13) }) }
  type SparseLog = Write[InitCol[(-2), 512], 341, 48]
  type PostArr[L <: WriteLog, M <: Int, Y <: Int] <: Int = Tuple1[Write[L, 247, (M + (Y * 3)) + (-4)]] match { case Tuple1[l2] => (Read[l2, 247] + Read[l2, 341]) + (Read[l2, 432] * 1) }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = PostArr[SparseLog, Lib[90], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, (-2)] =:= 79]
  val rtloCheck1 = summon[Rtlo[LibV1, 0] =:= 85]
  val rtloCheck2 = summon[Rtlo[LibV1, 5] =:= 100]
