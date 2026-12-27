package arfatect.mut.refprobe.M4b_downstream_sink

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0288_RefCheck:
  import arfatect.mut.oh.M4b_downstream_sink.MutProg0288_OpenHolesRTLO.Rtlo
  type LibRef[U <: Int] = (((SafeDiv[((U + 3) * 4), 2] - 8) + 4) - 4)
  val refCheck0 = summon[Rtlo[LibRef, (-8)] =:= 3810]
