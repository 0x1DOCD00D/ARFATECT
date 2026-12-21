package arfatect.mut.oh.M3_mutable_array

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0183_OpenHolesRTLO:
  type LibV1[U <: Int] <: Int = (U > 10) match { case true => ((U * (-2)) - 3); case false => ((U * 1) + 3) }
  type SparseLog = Write[InitCol[(-3), 128], 43, 19]
  type PostArr[L <: WriteLog, M <: Int, Y <: Int] <: Int = Tuple1[Write[L, 48, (M + (Y * 3)) + 2]] match { case Tuple1[l2] => (Read[l2, 48] + Read[l2, 43]) + (Read[l2, 108] * 2) }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = PostArr[SparseLog, Lib[33], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, (-6)] =:= (-72)]
  val rtloCheck1 = summon[Rtlo[LibV1, (-3)] =:= (-63)]
  val rtloCheck2 = summon[Rtlo[LibV1, 14] =:= (-12)]
