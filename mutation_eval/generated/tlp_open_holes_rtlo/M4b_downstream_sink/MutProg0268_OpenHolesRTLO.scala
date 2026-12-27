package arfatect.mut.oh.M4b_downstream_sink

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0268_OpenHolesRTLO:
  type LibV1[U <: Int] <: Int = (U > 11) match { case true => ((U * 3) - 5); case false => ((U * 1) + 10) }
  type DownModel[M <: Int, Y <: Int] <: Int = (M, Y) match { case (322, 3) => 5922; case (322, 4) => 5906; case (322, 7) => 6026 }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = DownModel[Lib[109], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, 3] =:= 5922]
  val rtloCheck1 = summon[Rtlo[LibV1, 4] =:= 5906]
  val rtloCheck2 = summon[Rtlo[LibV1, 7] =:= 6026]
