package arfatect.mut.oh.M3_mutable_array

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0169_OpenHolesRTLO:
  type LibV1[U <: Int] <: Int = (U > 21) match { case true => ((U * 3) - 12); case false => ((U * 3) + 10) }
  type SparseLog = Write[InitCol[3, 1000], 678, 10]
  type PostArr[L <: WriteLog, M <: Int, Y <: Int] <: Int = Tuple1[Write[L, 187, (M + (Y * 3)) + 5]] match { case Tuple1[l2] => (Read[l2, 187] + Read[l2, 678]) + (Read[l2, 360] * 2) }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = PostArr[SparseLog, Lib[15], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, (-4)] =:= 64]
  val rtloCheck1 = summon[Rtlo[LibV1, 6] =:= 94]
  val rtloCheck2 = summon[Rtlo[LibV1, 8] =:= 100]
