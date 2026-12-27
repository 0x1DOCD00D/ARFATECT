package arfatect.mut.refprobe.M4b_downstream_sink

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0261_RefCheck:
  import arfatect.mut.oh.M4b_downstream_sink.MutProg0261_OpenHolesRTLO.Rtlo
  type LibRef[U <: Int] = ((((SafeMod[((U * 2) + 4), 9] * 2) + 3) + 5) - 5)
  val refCheck0 = summon[Rtlo[LibRef, (-8)] =:= 850]
