package arfatect.mut.oh.M4b_downstream_sink

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0278_OpenHolesRTLO:
  type LibV1[U <: Int] <: Int = (U < (-2)) match { case true => (U + 5); case false => ((U < 6) match { case true => ((U * 2) - 4); case false => (SafeDiv[U, 2] + 13) }) }
  type DownModel[M <: Int, Y <: Int] <: Int = (M, Y) match { case (132, 3) => 4097; case (132, 5) => 4799; case (132, 13) => 4599 }
  type Rtlo[Lib[_ <: Int] <: Int, Y <: Int] = DownModel[Lib[238], Y]
  val rtloCheck0 = summon[Rtlo[LibV1, 3] =:= 4097]
  val rtloCheck1 = summon[Rtlo[LibV1, 5] =:= 4799]
  val rtloCheck2 = summon[Rtlo[LibV1, 13] =:= 4599]
