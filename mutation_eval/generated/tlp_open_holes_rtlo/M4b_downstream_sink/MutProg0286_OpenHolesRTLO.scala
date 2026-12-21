package arfatect.mut.oh.M4b_downstream_sink

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0286_OpenHolesRTLO:
  type LibV1[U <: Int] = (SafeDiv[((U + 4) * 5), 2] - (-5))
  type DownModel[M <: Int, Y <: Int] <: Int = (M, Y) match { case ((-197), 8) => (-1619); case ((-197), 9) => (-1637); case ((-197), 14) => (-1099) }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = DownModel[Lib[(-85)], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, 8] =:= (-1619)]
  val rtloCheck1 = summon[Rtlo[LibV1, 9] =:= (-1637)]
  val rtloCheck2 = summon[Rtlo[LibV1, 14] =:= (-1099)]
