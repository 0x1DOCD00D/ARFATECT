package arfatect.mut.oh.M3_mutable_array

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0158_OpenHolesRTLO:
  type LibV1[U <: Int] <: Int = (U > 17) match { case true => ((U * 3) - 2); case false => ((U * 2) + 2) }
  type SparseLog = Write[InitCol[2, 32], 15, 37]
  type PostArr[L <: WriteLog, M <: Int, Y <: Int] <: Int = Tuple1[Write[L, 31, (M + (Y * (-2))) + 7]] match { case Tuple1[l2] => (Read[l2, 31] + Read[l2, 15]) + (Read[l2, 9] * 1) }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = PostArr[SparseLog, Lib[68], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, (-8)] =:= 264]
  val rtloCheck1 = summon[Rtlo[LibV1, 6] =:= 236]
  val rtloCheck2 = summon[Rtlo[LibV1, 7] =:= 234]
