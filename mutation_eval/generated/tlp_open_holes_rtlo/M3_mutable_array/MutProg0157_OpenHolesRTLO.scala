package arfatect.mut.oh.M3_mutable_array

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0157_OpenHolesRTLO:
  type LibV1[U <: Int] = ((SafeMod[((U * 2) + 10), 9] * 4) + (-5))
  type SparseLog = Write[InitCol[(-3), 1000], 603, 49]
  type PostArr[L <: WriteLog, M <: Int, Y <: Int] <: Int = Tuple1[Write[L, 145, (M + (Y * 3)) + (-2)]] match { case Tuple1[l2] => (Read[l2, 145] + Read[l2, 603]) + (Read[l2, 322] * 1) }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = PostArr[SparseLog, Lib[91], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, 5] =:= 66]
  val rtloCheck1 = summon[Rtlo[LibV1, 12] =:= 87]
  val rtloCheck2 = summon[Rtlo[LibV1, 15] =:= 96]
