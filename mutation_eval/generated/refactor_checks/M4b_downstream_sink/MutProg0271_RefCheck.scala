package arfatect.mut.refprobe.M4b_downstream_sink

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0271_RefCheck:
  import arfatect.mut.oh.M4b_downstream_sink.MutProg0271_OpenHolesRTLO.Rtlo
  type LibRef[U <: Int] = ((((SafeMod[((U * 2) + 9), 11] * 2) + (-2)) + 4) - 4)
  val refCheck0 = summon[Rtlo[LibRef, (-1)] =:= 618]
