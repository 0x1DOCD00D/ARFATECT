package arfatect.mut.oh.M4b_downstream_sink

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0284_OpenHolesRTLO:
  type LibV1[U <: Int] = ((SafeMod[((U * 5) + 10), 9] * 4) + 5)
  type DownModel[M <: Int, Y <: Int] <: Int = (M, Y) match { case ((-7), 4) => (-14); case ((-7), 12) => (-222); case ((-7), 15) => (-270) }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = DownModel[Lib[(-134)], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, 4] =:= (-14)]
  val rtloCheck1 = summon[Rtlo[LibV1, 12] =:= (-222)]
  val rtloCheck2 = summon[Rtlo[LibV1, 15] =:= (-270)]
