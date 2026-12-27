package arfatect.mut.oh.M3_mutable_array

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0189_OpenHolesRTLO:
  type LibV1[U <: Int] <: Int = (U < 0) match { case true => (U + 2); case false => ((U < 14) match { case true => ((U * 3) - 2); case false => (SafeDiv[U, 4] + 10) }) }
  type SparseLog = Write[InitCol[5, 1000], 980, 32]
  type PostArr[L <: WriteLog, M <: Int, Y <: Int] <: Int = Tuple1[Write[L, 763, (M + (Y * 3)) + (-4)]] match { case Tuple1[l2] => (Read[l2, 763] + Read[l2, 980]) + (Read[l2, 307] * 1) }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = PostArr[SparseLog, Lib[57], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, (-3)] =:= 48]
  val rtloCheck1 = summon[Rtlo[LibV1, 9] =:= 84]
  val rtloCheck2 = summon[Rtlo[LibV1, 11] =:= 90]
