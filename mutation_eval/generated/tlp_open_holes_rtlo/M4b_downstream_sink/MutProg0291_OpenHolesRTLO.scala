package arfatect.mut.oh.M4b_downstream_sink

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0291_OpenHolesRTLO:
  type LibV1[U <: Int] = ((SafeMod[((U * 5) + 7), 5] * 3) + 2)
  type DownModel[M <: Int, Y <: Int] <: Int = (M, Y) match { case ((-7), (-8)) => (-63); case ((-7), (-1)) => 10; case ((-7), 0) => 9 }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = DownModel[Lib[(-79)], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, (-8)] =:= (-63)]
  val rtloCheck1 = summon[Rtlo[LibV1, (-1)] =:= 10]
  val rtloCheck2 = summon[Rtlo[LibV1, 0] =:= 9]
