package arfatect.mut.oh.M4b_downstream_sink

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0298_OpenHolesRTLO:
  type LibV1[U <: Int] <: Int = (U < 5) match { case true => (U + 4); case false => ((U < 23) match { case true => ((U * 2) - 5); case false => (SafeDiv[U, 4] + 9) }) }
  type DownModel[M <: Int, Y <: Int] <: Int = (M, Y) match { case (47, (-5)) => 2951; case (47, (-4)) => 3133; case (47, 1) => 3059 }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = DownModel[Lib[154], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, (-5)] =:= 2951]
  val rtloCheck1 = summon[Rtlo[LibV1, (-4)] =:= 3133]
  val rtloCheck2 = summon[Rtlo[LibV1, 1] =:= 3059]
