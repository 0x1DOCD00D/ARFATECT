package arfatect.mut.oh.M4b_downstream_sink

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0297_OpenHolesRTLO:
  type LibV1[U <: Int] <: Int = (U < 3) match { case true => (U + 8); case false => ((U < 18) match { case true => ((U * 2) - 7); case false => (SafeDiv[U, 4] + 7) }) }
  type DownModel[M <: Int, Y <: Int] <: Int = (M, Y) match { case (19, (-3)) => 890; case (19, 3) => 776; case (19, 13) => 618 }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = DownModel[Lib[48], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, (-3)] =:= 890]
  val rtloCheck1 = summon[Rtlo[LibV1, 3] =:= 776]
  val rtloCheck2 = summon[Rtlo[LibV1, 13] =:= 618]
