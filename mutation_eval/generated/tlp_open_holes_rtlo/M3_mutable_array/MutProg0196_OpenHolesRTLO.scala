package arfatect.mut.oh.M3_mutable_array

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0196_OpenHolesRTLO:
  type LibV1[U <: Int] <: Int = (U > (-5)) match { case true => ((U * (-2)) - 2); case false => ((U * 2) + 9) }
  type SparseLog = Write[InitCol[6, 512], 389, 20]
  type PostArr[L <: WriteLog, M <: Int, Y <: Int] <: Int = Tuple1[Write[L, 317, (M + (Y * (-2))) + 0]] match { case Tuple1[l2] => (Read[l2, 317] + Read[l2, 389]) + (Read[l2, 60] * 1) }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = PostArr[SparseLog, Lib[38], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, (-7)] =:= (-38)]
  val rtloCheck1 = summon[Rtlo[LibV1, (-1)] =:= (-50)]
  val rtloCheck2 = summon[Rtlo[LibV1, 11] =:= (-74)]
