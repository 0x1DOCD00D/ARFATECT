package arfatect.mut.oh.M4b_downstream_sink

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0275_OpenHolesRTLO:
  type LibV1[U <: Int] <: Int = (U < 0) match { case true => (U + 8); case false => ((U < 9) match { case true => ((U * 2) - 4); case false => (SafeDiv[U, 3] + 5) }) }
  type DownModel[M <: Int, Y <: Int] <: Int = (M, Y) match { case (106, (-5)) => 8228; case (106, 8) => 7741; case (106, 12) => 6937 }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = DownModel[Lib[303], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, (-5)] =:= 8228]
  val rtloCheck1 = summon[Rtlo[LibV1, 8] =:= 7741]
  val rtloCheck2 = summon[Rtlo[LibV1, 12] =:= 6937]
