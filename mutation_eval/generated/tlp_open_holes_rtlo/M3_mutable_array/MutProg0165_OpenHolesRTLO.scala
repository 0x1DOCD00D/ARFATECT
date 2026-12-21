package arfatect.mut.oh.M3_mutable_array

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0165_OpenHolesRTLO:
  type LibV1[U <: Int] = ((SafeMod[((U * 3) + 7), 5] * 2) + (-5))
  type SparseLog = Write[InitCol[8, 1000], 995, 16]
  type PostArr[L <: WriteLog, M <: Int, Y <: Int] <: Int = Tuple1[Write[L, 123, (M + (Y * (-2))) + 6]] match { case Tuple1[l2] => (Read[l2, 123] + Read[l2, 995]) + (Read[l2, 949] * 1) }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = PostArr[SparseLog, Lib[29], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, (-8)] =:= 49]
  val rtloCheck1 = summon[Rtlo[LibV1, (-3)] =:= 39]
  val rtloCheck2 = summon[Rtlo[LibV1, 6] =:= 21]
