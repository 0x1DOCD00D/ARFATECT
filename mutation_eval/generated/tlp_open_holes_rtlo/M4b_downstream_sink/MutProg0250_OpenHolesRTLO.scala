package arfatect.mut.oh.M4b_downstream_sink

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0250_OpenHolesRTLO:
  type LibV1[U <: Int] <: Int = (U < (-1)) match { case true => (U + 8); case false => ((U < 11) match { case true => ((U * 2) - 9); case false => (SafeDiv[U, 4] + 9) }) }
  type DownModel[M <: Int, Y <: Int] <: Int = (M, Y) match { case ((-38), 0) => (-1415); case ((-38), 2) => (-1307); case ((-38), 10) => (-1950) }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = DownModel[Lib[(-46)], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, 0] =:= (-1415)]
  val rtloCheck1 = summon[Rtlo[LibV1, 2] =:= (-1307)]
  val rtloCheck2 = summon[Rtlo[LibV1, 10] =:= (-1950)]
