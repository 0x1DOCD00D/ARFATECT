package arfatect.mut.oh.M4b_downstream_sink

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0263_OpenHolesRTLO:
  type LibV1[U <: Int] = ((SafeMod[((U * 2) + 11), 5] * 3) + (-2))
  type DownModel[M <: Int, Y <: Int] <: Int = (M, Y) match { case (10, (-8)) => 741; case (10, (-6)) => 667; case (10, 3) => 406 }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = DownModel[Lib[94], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, (-8)] =:= 741]
  val rtloCheck1 = summon[Rtlo[LibV1, (-6)] =:= 667]
  val rtloCheck2 = summon[Rtlo[LibV1, 3] =:= 406]
