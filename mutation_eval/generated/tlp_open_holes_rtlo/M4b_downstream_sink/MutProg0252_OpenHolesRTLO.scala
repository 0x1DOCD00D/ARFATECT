package arfatect.mut.oh.M4b_downstream_sink

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0252_OpenHolesRTLO:
  type LibV1[U <: Int] = (SafeDiv[((U + 3) * 4), 2] - 5)
  type DownModel[M <: Int, Y <: Int] <: Int = (M, Y) match { case ((-151), (-3)) => 7247; case ((-151), 6) => 7753; case ((-151), 13) => 8239 }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = DownModel[Lib[(-76)], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, (-3)] =:= 7247]
  val rtloCheck1 = summon[Rtlo[LibV1, 6] =:= 7753]
  val rtloCheck2 = summon[Rtlo[LibV1, 13] =:= 8239]
