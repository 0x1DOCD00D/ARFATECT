package arfatect.mut.refprobe.M4b_downstream_sink

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0280_RefCheck:
  import arfatect.mut.oh.M4b_downstream_sink.MutProg0280_OpenHolesRTLO.Rtlo
  type LibRef[U <: Int] = (((SafeDiv[((U + 13) * 3), 3] - (-3)) + 9) - 9)
  val refCheck0 = summon[Rtlo[LibRef, (-5)] =:= 222]
