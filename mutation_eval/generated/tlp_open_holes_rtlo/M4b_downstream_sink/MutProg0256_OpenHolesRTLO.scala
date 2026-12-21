package arfatect.mut.oh.M4b_downstream_sink

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0256_OpenHolesRTLO:
  type LibV1[U <: Int] = ((SafeMod[((U * 2) + 6), 5] * 4) + 5)
  type DownModel[M <: Int, Y <: Int] <: Int = (M, Y) match { case (13, (-8)) => 2035; case (13, 2) => 1543; case (13, 7) => 1345 }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = DownModel[Lib[128], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, (-8)] =:= 2035]
  val rtloCheck1 = summon[Rtlo[LibV1, 2] =:= 1543]
  val rtloCheck2 = summon[Rtlo[LibV1, 7] =:= 1345]
