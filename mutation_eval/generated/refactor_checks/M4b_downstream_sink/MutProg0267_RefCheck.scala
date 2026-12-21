package arfatect.mut.refprobe.M4b_downstream_sink

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0267_RefCheck:
  import arfatect.mut.oh.M4b_downstream_sink.MutProg0267_OpenHolesRTLO.Rtlo
  type LibRefBase[U <: Int] <: Int = (U < 0) match { case true => (U + 2); case false => ((U < 12) match { case true => ((U * 3) - 3); case false => (SafeDiv[U, 4] + 14) }) }
  type LibRef[U <: Int] = (LibRefBase[U] + 8) - 8
  val refCheck0 = summon[Rtlo[LibRef, (-7)] =:= 3930]
