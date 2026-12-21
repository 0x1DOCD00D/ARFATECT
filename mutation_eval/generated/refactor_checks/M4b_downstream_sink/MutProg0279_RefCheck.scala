package arfatect.mut.refprobe.M4b_downstream_sink

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0279_RefCheck:
  import arfatect.mut.oh.M4b_downstream_sink.MutProg0279_OpenHolesRTLO.Rtlo
  type LibRefBase[U <: Int] <: Int = (U > (-2)) match { case true => ((U * 2) - 1); case false => ((U * 3) + 7) }
  type LibRef[U <: Int] = (LibRefBase[U] + 3) - 3
  val refCheck0 = summon[Rtlo[LibRef, (-5)] =:= 10698]
