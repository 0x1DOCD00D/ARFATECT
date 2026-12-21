package arfatect.mut.mutprobe.M4b_downstream_sink

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0250_MutCheck:
  import arfatect.mut.oh.M4b_downstream_sink.MutProg0250_OpenHolesRTLO.Rtlo
  type LibMutBase[U <: Int] <: Int = (U < (-1)) match { case true => (U + 8); case false => ((U < 11) match { case true => ((U * 2) - 9); case false => (SafeDiv[U, 4] + 9) }) }
  type LibMut[U <: Int] = LibMutBase[U] + (-2)
  val mutCheck = summon[Rtlo[LibMut, 0] =:= (-1415)]
