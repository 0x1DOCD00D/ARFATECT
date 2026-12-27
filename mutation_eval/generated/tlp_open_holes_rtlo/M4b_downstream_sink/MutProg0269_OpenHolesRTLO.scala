package arfatect.mut.oh.M4b_downstream_sink

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0269_OpenHolesRTLO:
  type LibV1[U <: Int] = ((SafeMod[((U * 5) + 5), 11] * 2) + 7)
  type DownModel[M <: Int, Y <: Int] <: Int = (M, Y) match { case (11, (-5)) => 1424; case (11, (-2)) => 1323; case (11, (-1)) => 1244 }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = DownModel[Lib[281], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, (-5)] =:= 1424]
  val rtloCheck1 = summon[Rtlo[LibV1, (-2)] =:= 1323]
  val rtloCheck2 = summon[Rtlo[LibV1, (-1)] =:= 1244]
