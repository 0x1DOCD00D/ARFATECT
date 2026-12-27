package arfatect.mut.refprobe.M4b_downstream_sink

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0286_RefCheck:
  import arfatect.mut.oh.M4b_downstream_sink.MutProg0286_OpenHolesRTLO.Rtlo
  type LibRef[U <: Int] = (((SafeDiv[((U + 4) * 5), 2] - (-5)) + 5) - 5)
  val refCheck0 = summon[Rtlo[LibRef, 8] =:= (-1619)]
