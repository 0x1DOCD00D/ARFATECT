package arfatect.mut.refprobe.M4b_downstream_sink

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0296_RefCheck:
  import arfatect.mut.oh.M4b_downstream_sink.MutProg0296_OpenHolesRTLO.Rtlo
  type LibRef[U <: Int] = ((((SafeMod[((U * 3) + 2), 7] * 2) + 2) + 5) - 5)
  val refCheck0 = summon[Rtlo[LibRef, (-8)] =:= (-225)]
