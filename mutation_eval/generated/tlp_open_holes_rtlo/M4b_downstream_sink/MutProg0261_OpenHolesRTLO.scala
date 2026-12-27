package arfatect.mut.oh.M4b_downstream_sink

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0261_OpenHolesRTLO:
  type LibV1[U <: Int] = ((SafeMod[((U * 2) + 4), 9] * 2) + 3)
  type DownModel[M <: Int, Y <: Int] <: Int = (M, Y) match { case (13, (-8)) => 850; case (13, (-3)) => 733; case (13, 10) => 400 }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = DownModel[Lib[212], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, (-8)] =:= 850]
  val rtloCheck1 = summon[Rtlo[LibV1, (-3)] =:= 733]
  val rtloCheck2 = summon[Rtlo[LibV1, 10] =:= 400]
