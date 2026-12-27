package arfatect.mut.mutprobe.M4b_downstream_sink

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0278_MutCheck:
  import arfatect.mut.oh.M4b_downstream_sink.MutProg0278_OpenHolesRTLO.Rtlo
  type LibMutBase[U <: Int] <: Int = (U < (-2)) match { case true => (U + 5); case false => ((U < 6) match { case true => ((U * 2) - 4); case false => (SafeDiv[U, 2] + 13) }) }
  type LibMut[U <: Int] = LibMutBase[U] + (-2)
  val mutCheck = summon[Rtlo[LibMut, 3] =:= 4097]
