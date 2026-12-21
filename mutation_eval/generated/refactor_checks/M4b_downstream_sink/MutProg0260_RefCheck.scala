package arfatect.mut.refprobe.M4b_downstream_sink

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0260_RefCheck:
  import arfatect.mut.oh.M4b_downstream_sink.MutProg0260_OpenHolesRTLO.Rtlo
  type LibRefBase[U <: Int] <: Int = (U > 0) match { case true => ((U * 3) - 4); case false => ((U * 1) + 1) }
  type LibRef[U <: Int] = (LibRefBase[U] + 7) - 7
  val refCheck0 = summon[Rtlo[LibRef, 0] =:= 5636]
