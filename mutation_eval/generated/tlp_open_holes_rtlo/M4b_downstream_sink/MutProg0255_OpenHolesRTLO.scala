package arfatect.mut.oh.M4b_downstream_sink

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0255_OpenHolesRTLO:
  type LibV1[U <: Int] = (SafeDiv[((U + 6) * 3), 3] - 7)
  type DownModel[M <: Int, Y <: Int] <: Int = (M, Y) match { case ((-27), (-7)) => (-111); case ((-27), (-3)) => (-55); case ((-27), 4) => (-79) }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = DownModel[Lib[(-26)], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, (-7)] =:= (-111)]
  val rtloCheck1 = summon[Rtlo[LibV1, (-3)] =:= (-55)]
  val rtloCheck2 = summon[Rtlo[LibV1, 4] =:= (-79)]
