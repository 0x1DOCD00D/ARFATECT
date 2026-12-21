package arfatect.mut.refprobe.M4b_downstream_sink

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0265_RefCheck:
  import arfatect.mut.oh.M4b_downstream_sink.MutProg0265_OpenHolesRTLO.Rtlo
  type LibRef[U <: Int] = (((SafeDiv[((U + 14) * 3), 2] - (-5)) + 3) - 3)
  val refCheck0 = summon[Rtlo[LibRef, (-5)] =:= 7288]
