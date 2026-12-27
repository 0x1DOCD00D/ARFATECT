package arfatect.mut.mutprobe.M4b_downstream_sink

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0290_MutCheck:
  import arfatect.mut.oh.M4b_downstream_sink.MutProg0290_OpenHolesRTLO.Rtlo
  type LibMutBase[U <: Int] <: Int = (U < 6) match { case true => (U + 3); case false => ((U < 22) match { case true => ((U * 2) - 2); case false => (SafeDiv[U, 4] + 11) }) }
  type LibMut[U <: Int] = LibMutBase[U] + (-2)
  val mutCheck = summon[Rtlo[LibMut, 8] =:= 796]
