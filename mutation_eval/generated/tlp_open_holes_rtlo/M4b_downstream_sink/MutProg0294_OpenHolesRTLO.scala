package arfatect.mut.oh.M4b_downstream_sink

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0294_OpenHolesRTLO:
  type LibV1[U <: Int] = (SafeDiv[((U + 12) * 4), 3] - (-3))
  type DownModel[M <: Int, Y <: Int] <: Int = (M, Y) match { case (159, (-7)) => 7397; case (159, (-6)) => 7221; case (159, 3) => 6613 }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = DownModel[Lib[105], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, (-7)] =:= 7397]
  val rtloCheck1 = summon[Rtlo[LibV1, (-6)] =:= 7221]
  val rtloCheck2 = summon[Rtlo[LibV1, 3] =:= 6613]
