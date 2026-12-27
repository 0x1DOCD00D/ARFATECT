package arfatect.mut.refprobe.M4b_downstream_sink

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0272_RefCheck:
  import arfatect.mut.oh.M4b_downstream_sink.MutProg0272_OpenHolesRTLO.Rtlo
  type LibRefBase[U <: Int] <: Int = (U > 8) match { case true => ((U * (-2)) - 5); case false => ((U * 2) + 8) }
  type LibRef[U <: Int] = (LibRefBase[U] + 2) - 2
  val refCheck0 = summon[Rtlo[LibRef, 7] =:= (-4787)]
