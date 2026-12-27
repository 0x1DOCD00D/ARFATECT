package arfatect.mut.oh.M4b_downstream_sink

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0299_OpenHolesRTLO:
  type LibV1[U <: Int] = ((SafeMod[((U * 3) + 2), 11] * 2) + 5)
  type DownModel[M <: Int, Y <: Int] <: Int = (M, Y) match { case (19, (-6)) => 2012; case (19, (-1)) => 1725; case (19, 14) => 968 }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = DownModel[Lib[196], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, (-6)] =:= 2012]
  val rtloCheck1 = summon[Rtlo[LibV1, (-1)] =:= 1725]
  val rtloCheck2 = summon[Rtlo[LibV1, 14] =:= 968]
