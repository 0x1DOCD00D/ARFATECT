package arfatect.mut.refprobe.M4b_downstream_sink

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0290_RefCheck:
  import arfatect.mut.oh.M4b_downstream_sink.MutProg0290_OpenHolesRTLO.Rtlo
  type LibRefBase[U <: Int] <: Int = (U < 6) match { case true => (U + 3); case false => ((U < 22) match { case true => ((U * 2) - 2); case false => (SafeDiv[U, 4] + 11) }) }
  type LibRef[U <: Int] = (LibRefBase[U] + 2) - 2
  val refCheck0 = summon[Rtlo[LibRef, 8] =:= 796]
