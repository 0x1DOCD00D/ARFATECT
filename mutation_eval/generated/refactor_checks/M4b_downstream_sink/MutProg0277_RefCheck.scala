package arfatect.mut.refprobe.M4b_downstream_sink

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0277_RefCheck:
  import arfatect.mut.oh.M4b_downstream_sink.MutProg0277_OpenHolesRTLO.Rtlo
  type LibRef[U <: Int] = ((((SafeMod[((U * 5) + 9), 7] * 3) + 10) + 3) - 3)
  val refCheck0 = summon[Rtlo[LibRef, (-6)] =:= 1065]
