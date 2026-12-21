package arfatect.mut.oh.M4b_downstream_sink

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0274_OpenHolesRTLO:
  type LibV1[U <: Int] <: Int = (U > 25) match { case true => ((U * (-2)) - 5); case false => ((U * 3) + 7) }
  type DownModel[M <: Int, Y <: Int] <: Int = (M, Y) match { case ((-733), (-6)) => (-2435); case ((-733), (-5)) => (-4110); case ((-733), 6) => (-1767) }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = DownModel[Lib[364], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, (-6)] =:= (-2435)]
  val rtloCheck1 = summon[Rtlo[LibV1, (-5)] =:= (-4110)]
  val rtloCheck2 = summon[Rtlo[LibV1, 6] =:= (-1767)]
