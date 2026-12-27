package arfatect.mut.oh.M3_mutable_array

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0166_OpenHolesRTLO:
  type LibV1[U <: Int] <: Int = (U < 4) match { case true => (U + 2); case false => ((U < 21) match { case true => ((U * 3) - 2); case false => (SafeDiv[U, 2] + 6) }) }
  type SparseLog = Write[InitCol[1, 32], 29, 41]
  type PostArr[L <: WriteLog, M <: Int, Y <: Int] <: Int = Tuple1[Write[L, 18, (M + (Y * (-2))) + (-4)]] match { case Tuple1[l2] => (Read[l2, 18] + Read[l2, 29]) + (Read[l2, 25] * 2) }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = PostArr[SparseLog, Lib[79], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, (-5)] =:= 94]
  val rtloCheck1 = summon[Rtlo[LibV1, 0] =:= 84]
  val rtloCheck2 = summon[Rtlo[LibV1, 8] =:= 68]
