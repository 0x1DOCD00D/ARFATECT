package arfatect.mut.oh.M4b_downstream_sink

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0282_OpenHolesRTLO:
  type LibV1[U <: Int] <: Int = (U > 6) match { case true => ((U * 2) - 6); case false => ((U * 3) + 6) }
  type DownModel[M <: Int, Y <: Int] <: Int = (M, Y) match { case (170, (-8)) => 4560; case (170, 3) => 4609; case (170, 6) => 4494 }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = DownModel[Lib[88], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, (-8)] =:= 4560]
  val rtloCheck1 = summon[Rtlo[LibV1, 3] =:= 4609]
  val rtloCheck2 = summon[Rtlo[LibV1, 6] =:= 4494]
