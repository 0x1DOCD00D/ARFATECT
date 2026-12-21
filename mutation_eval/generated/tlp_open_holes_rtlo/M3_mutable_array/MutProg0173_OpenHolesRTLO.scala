package arfatect.mut.oh.M3_mutable_array

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0173_OpenHolesRTLO:
  type LibV1[U <: Int] <: Int = (U < 1) match { case true => (U + 10); case false => ((U < 15) match { case true => ((U * 3) - 9); case false => (SafeDiv[U, 4] + 5) }) }
  type SparseLog = Write[InitCol[6, 1000], 527, 23]
  type PostArr[L <: WriteLog, M <: Int, Y <: Int] <: Int = Tuple1[Write[L, 974, (M + (Y * (-2))) + 0]] match { case Tuple1[l2] => (Read[l2, 974] + Read[l2, 527]) + (Read[l2, 414] * 2) }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = PostArr[SparseLog, Lib[45], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, (-8)] =:= 67]
  val rtloCheck1 = summon[Rtlo[LibV1, 1] =:= 49]
  val rtloCheck2 = summon[Rtlo[LibV1, 8] =:= 35]
