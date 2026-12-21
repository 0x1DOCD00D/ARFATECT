package arfatect.mut.refprobe.M4b_downstream_sink

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0285_RefCheck:
  import arfatect.mut.oh.M4b_downstream_sink.MutProg0285_OpenHolesRTLO.Rtlo
  type LibRefBase[U <: Int] <: Int = (U > 17) match { case true => ((U * 2) - 3); case false => ((U * 1) + 12) }
  type LibRef[U <: Int] = (LibRefBase[U] + 5) - 5
  val refCheck0 = summon[Rtlo[LibRef, (-8)] =:= 93]
