package arfatect.mut.oh.M3_mutable_array

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0193_OpenHolesRTLO:
  type LibV1[U <: Int] <: Int = (U > 25) match { case true => ((U * (-2)) - 5); case false => ((U * 1) + 6) }
  type SparseLog = Write[InitCol[2, 1000], 989, 23]
  type PostArr[L <: WriteLog, M <: Int, Y <: Int] <: Int = Tuple1[Write[L, 282, (M + (Y * (-2))) + (-1)]] match { case Tuple1[l2] => (Read[l2, 282] + Read[l2, 989]) + (Read[l2, 246] * 2) }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = PostArr[SparseLog, Lib[43], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, (-1)] =:= (-63)]
  val rtloCheck1 = summon[Rtlo[LibV1, 4] =:= (-73)]
  val rtloCheck2 = summon[Rtlo[LibV1, 12] =:= (-89)]
