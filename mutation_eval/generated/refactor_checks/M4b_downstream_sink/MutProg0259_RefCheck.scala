package arfatect.mut.refprobe.M4b_downstream_sink

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0259_RefCheck:
  import arfatect.mut.oh.M4b_downstream_sink.MutProg0259_OpenHolesRTLO.Rtlo
  type LibRefBase[U <: Int] <: Int = (U < 5) match { case true => (U + 9); case false => ((U < 14) match { case true => ((U * 3) - 1); case false => (SafeDiv[U, 4] + 14) }) }
  type LibRef[U <: Int] = (LibRefBase[U] + 6) - 6
  val refCheck0 = summon[Rtlo[LibRef, (-5)] =:= 1511]
