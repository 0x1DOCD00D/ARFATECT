package arfatect.mut.refprobe.M4b_downstream_sink

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0294_RefCheck:
  import arfatect.mut.oh.M4b_downstream_sink.MutProg0294_OpenHolesRTLO.Rtlo
  type LibRef[U <: Int] = (((SafeDiv[((U + 12) * 4), 3] - (-3)) + 7) - 7)
  val refCheck0 = summon[Rtlo[LibRef, (-7)] =:= 7397]
