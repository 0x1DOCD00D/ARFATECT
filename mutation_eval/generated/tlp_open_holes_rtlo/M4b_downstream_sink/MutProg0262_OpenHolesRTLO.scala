package arfatect.mut.oh.M4b_downstream_sink

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0262_OpenHolesRTLO:
  type LibV1[U <: Int] <: Int = (U > 1) match { case true => ((U * 3) - 10); case false => ((U * 1) + 10) }
  type DownModel[M <: Int, Y <: Int] <: Int = (M, Y) match { case (314, (-6)) => 17891; case (314, 2) => 17347; case (314, 7) => 15467 }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = DownModel[Lib[108], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, (-6)] =:= 17891]
  val rtloCheck1 = summon[Rtlo[LibV1, 2] =:= 17347]
  val rtloCheck2 = summon[Rtlo[LibV1, 7] =:= 15467]
