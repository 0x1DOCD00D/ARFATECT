package arfatect.mut.oh.M3_mutable_array

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0177_OpenHolesRTLO:
  type LibV1[U <: Int] <: Int = (U < (-3)) match { case true => (U + 3); case false => ((U < 2) match { case true => ((U * 3) - 2); case false => (SafeDiv[U, 4] + 5) }) }
  type SparseLog = Write[InitCol[(-4), 1000], 792, 21]
  type PostArr[L <: WriteLog, M <: Int, Y <: Int] <: Int = Tuple1[Write[L, 40, (M + (Y * (-2))) + (-5)]] match { case Tuple1[l2] => (Read[l2, 40] + Read[l2, 792]) + (Read[l2, 330] * 1) }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = PostArr[SparseLog, Lib[36], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, (-6)] =:= 38]
  val rtloCheck1 = summon[Rtlo[LibV1, 3] =:= 20]
  val rtloCheck2 = summon[Rtlo[LibV1, 13] =:= 0]
