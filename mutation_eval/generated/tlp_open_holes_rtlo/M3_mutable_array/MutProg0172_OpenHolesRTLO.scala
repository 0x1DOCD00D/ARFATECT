package arfatect.mut.oh.M3_mutable_array

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0172_OpenHolesRTLO:
  type LibV1[U <: Int] <: Int = (U < (-4)) match { case true => (U + 8); case false => ((U < 9) match { case true => ((U * 3) - 1); case false => (SafeDiv[U, 3] + 6) }) }
  type SparseLog = Write[InitCol[(-4), 512], 413, 45]
  type PostArr[L <: WriteLog, M <: Int, Y <: Int] <: Int = Tuple1[Write[L, 255, (M + (Y * 2)) + 4]] match { case Tuple1[l2] => (Read[l2, 255] + Read[l2, 413]) + (Read[l2, 30] * 1) }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = PostArr[SparseLog, Lib[83], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, 7] =:= 92]
  val rtloCheck1 = summon[Rtlo[LibV1, 9] =:= 96]
  val rtloCheck2 = summon[Rtlo[LibV1, 13] =:= 104]
