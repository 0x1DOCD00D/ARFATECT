package arfatect.mut.mutprobe.M4b_downstream_sink

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0251_MutCheck:
  import arfatect.mut.oh.M4b_downstream_sink.MutProg0251_OpenHolesRTLO.Rtlo
  type LibMutBase[U <: Int] <: Int = (U < 3) match { case true => (U + 7); case false => ((U < 8) match { case true => ((U * 2) - 3); case false => (SafeDiv[U, 4] + 14) }) }
  type LibMut[U <: Int] = LibMutBase[U] + 2
  val mutCheck = summon[Rtlo[LibMut, (-5)] =:= 5926]
