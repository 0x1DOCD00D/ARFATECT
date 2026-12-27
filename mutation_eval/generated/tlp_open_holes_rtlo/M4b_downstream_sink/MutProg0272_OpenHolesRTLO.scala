package arfatect.mut.oh.M4b_downstream_sink

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0272_OpenHolesRTLO:
  type LibV1[U <: Int] <: Int = (U > 8) match { case true => ((U * (-2)) - 5); case false => ((U * 2) + 8) }
  type DownModel[M <: Int, Y <: Int] <: Int = (M, Y) match { case ((-689), 7) => (-4787); case ((-689), 10) => (-4795); case ((-689), 12) => (-4555) }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = DownModel[Lib[342], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, 7] =:= (-4787)]
  val rtloCheck1 = summon[Rtlo[LibV1, 10] =:= (-4795)]
  val rtloCheck2 = summon[Rtlo[LibV1, 12] =:= (-4555)]
