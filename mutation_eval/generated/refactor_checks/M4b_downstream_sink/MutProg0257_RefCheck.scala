package arfatect.mut.refprobe.M4b_downstream_sink

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0257_RefCheck:
  import arfatect.mut.oh.M4b_downstream_sink.MutProg0257_OpenHolesRTLO.Rtlo
  type LibRefBase[U <: Int] <: Int = (U < 6) match { case true => (U + 8); case false => ((U < 18) match { case true => ((U * 2) - 2); case false => (SafeDiv[U, 4] + 4) }) }
  type LibRef[U <: Int] = (LibRefBase[U] + 5) - 5
  val refCheck0 = summon[Rtlo[LibRef, 3] =:= 1328]
