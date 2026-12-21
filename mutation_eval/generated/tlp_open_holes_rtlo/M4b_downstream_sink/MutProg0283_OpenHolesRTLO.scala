package arfatect.mut.oh.M4b_downstream_sink

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0283_OpenHolesRTLO:
  type LibV1[U <: Int] = ((SafeMod[((U * 3) + 10), 9] * 2) + 5)
  type DownModel[M <: Int, Y <: Int] <: Int = (M, Y) match { case (13, (-4)) => 843; case (13, (-3)) => 857; case (13, 5) => 569 }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = DownModel[Lib[229], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, (-4)] =:= 843]
  val rtloCheck1 = summon[Rtlo[LibV1, (-3)] =:= 857]
  val rtloCheck2 = summon[Rtlo[LibV1, 5] =:= 569]
