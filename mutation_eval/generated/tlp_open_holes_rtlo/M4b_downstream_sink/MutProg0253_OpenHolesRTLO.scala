package arfatect.mut.oh.M4b_downstream_sink

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0253_OpenHolesRTLO:
  type LibV1[U <: Int] = ((SafeMod[((U * 5) + 5), 9] * 4) + (-5))
  type DownModel[M <: Int, Y <: Int] <: Int = (M, Y) match { case ((-17), 6) => (-77); case ((-17), 12) => (-117); case ((-17), 15) => (-109) }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = DownModel[Lib[(-52)], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, 6] =:= (-77)]
  val rtloCheck1 = summon[Rtlo[LibV1, 12] =:= (-117)]
  val rtloCheck2 = summon[Rtlo[LibV1, 15] =:= (-109)]
