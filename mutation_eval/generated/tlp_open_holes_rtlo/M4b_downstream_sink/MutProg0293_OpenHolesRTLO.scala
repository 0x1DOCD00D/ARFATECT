package arfatect.mut.oh.M4b_downstream_sink

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0293_OpenHolesRTLO:
  type LibV1[U <: Int] <: Int = (U < 5) match { case true => (U + 3); case false => ((U < 13) match { case true => ((U * 2) - 3); case false => (SafeDiv[U, 4] + 3) }) }
  type DownModel[M <: Int, Y <: Int] <: Int = (M, Y) match { case (14, 1) => 548; case (14, 7) => 386; case (14, 11) => 302 }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = DownModel[Lib[44], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, 1] =:= 548]
  val rtloCheck1 = summon[Rtlo[LibV1, 7] =:= 386]
  val rtloCheck2 = summon[Rtlo[LibV1, 11] =:= 302]
