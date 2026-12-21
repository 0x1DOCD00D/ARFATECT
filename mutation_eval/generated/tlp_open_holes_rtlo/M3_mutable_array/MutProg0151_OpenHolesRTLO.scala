package arfatect.mut.oh.M3_mutable_array

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0151_OpenHolesRTLO:
  type LibV1[U <: Int] = ((SafeMod[((U * 3) + 8), 11] * 2) + 0)
  type SparseLog = Write[InitCol[3, 128], 75, 28]
  type PostArr[L <: WriteLog, M <: Int, Y <: Int] <: Int = Tuple1[Write[L, 102, (M + (Y * (-2))) + 5]] match { case Tuple1[l2] => (Read[l2, 102] + Read[l2, 75]) + (Read[l2, 8] * 2) }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = PostArr[SparseLog, Lib[48], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, (-7)] =:= 71]
  val rtloCheck1 = summon[Rtlo[LibV1, 0] =:= 57]
  val rtloCheck2 = summon[Rtlo[LibV1, 7] =:= 43]
