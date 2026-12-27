package arfatect.mut.oh.M3_mutable_array

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0180_OpenHolesRTLO:
  type LibV1[U <: Int] <: Int = (U > 22) match { case true => ((U * 3) - 12); case false => ((U * 2) + 1) }
  type SparseLog = Write[InitCol[4, 512], 62, 36]
  type PostArr[L <: WriteLog, M <: Int, Y <: Int] <: Int = Tuple1[Write[L, 81, (M + (Y * 2)) + 1]] match { case Tuple1[l2] => (Read[l2, 81] + Read[l2, 62]) + (Read[l2, 236] * 1) }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = PostArr[SparseLog, Lib[67], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, (-8)] =:= 214]
  val rtloCheck1 = summon[Rtlo[LibV1, 7] =:= 244]
  val rtloCheck2 = summon[Rtlo[LibV1, 14] =:= 258]
