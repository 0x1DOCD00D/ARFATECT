package arfatect.mut.oh.M3_mutable_array

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0164_OpenHolesRTLO:
  type LibV1[U <: Int] <: Int = (U < 2) match { case true => (U + 2); case false => ((U < 10) match { case true => ((U * 2) - 4); case false => (SafeDiv[U, 4] + 9) }) }
  type SparseLog = Write[InitCol[(-1), 512], 312, 22]
  type PostArr[L <: WriteLog, M <: Int, Y <: Int] <: Int = Tuple1[Write[L, 155, (M + (Y * 3)) + 4]] match { case Tuple1[l2] => (Read[l2, 155] + Read[l2, 312]) + (Read[l2, 43] * 2) }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = PostArr[SparseLog, Lib[42], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, 5] =:= 58]
  val rtloCheck1 = summon[Rtlo[LibV1, 6] =:= 61]
  val rtloCheck2 = summon[Rtlo[LibV1, 13] =:= 82]
