package arfatect.mut.mutprobe.M4b_downstream_sink

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0283_MutCheck:
  import arfatect.mut.oh.M4b_downstream_sink.MutProg0283_OpenHolesRTLO.Rtlo
  type LibMut[U <: Int] = (((SafeMod[((U * 3) + 10), 9] * 2) + 5) + 2)
  val mutCheck = summon[Rtlo[LibMut, (-4)] =:= 843]
