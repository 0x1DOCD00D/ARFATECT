package arfatect.mut.refprobe.M4b_downstream_sink

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0276_RefCheck:
  import arfatect.mut.oh.M4b_downstream_sink.MutProg0276_OpenHolesRTLO.Rtlo
  type LibRef[U <: Int] = (((SafeDiv[((U + 2) * 5), 2] - 4) + 8) - 8)
  val refCheck0 = summon[Rtlo[LibRef, (-8)] =:= 9335]
