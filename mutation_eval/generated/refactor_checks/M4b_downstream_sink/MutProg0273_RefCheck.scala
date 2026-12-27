package arfatect.mut.refprobe.M4b_downstream_sink

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0273_RefCheck:
  import arfatect.mut.oh.M4b_downstream_sink.MutProg0273_OpenHolesRTLO.Rtlo
  type LibRefBase[U <: Int] <: Int = (U < 6) match { case true => (U + 4); case false => ((U < 12) match { case true => ((U * 2) - 5); case false => (SafeDiv[U, 4] + 14) }) }
  type LibRef[U <: Int] = (LibRefBase[U] + 6) - 6
  val refCheck0 = summon[Rtlo[LibRef, (-7)] =:= 1727]
