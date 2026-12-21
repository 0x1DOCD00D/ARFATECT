package arfatect.mut.oh.M4b_downstream_sink

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0257_OpenHolesRTLO:
  type LibV1[U <: Int] <: Int = (U < 6) match { case true => (U + 8); case false => ((U < 18) match { case true => ((U * 2) - 2); case false => (SafeDiv[U, 4] + 4) }) }
  type DownModel[M <: Int, Y <: Int] <: Int = (M, Y) match { case (47, 3) => 1328; case (47, 4) => 1243; case (47, 10) => 1165 }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = DownModel[Lib[172], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, 3] =:= 1328]
  val rtloCheck1 = summon[Rtlo[LibV1, 4] =:= 1243]
  val rtloCheck2 = summon[Rtlo[LibV1, 10] =:= 1165]
