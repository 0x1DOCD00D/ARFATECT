package arfatect.mut.mutprobe.M4b_downstream_sink

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0271_MutCheck:
  import arfatect.mut.oh.M4b_downstream_sink.MutProg0271_OpenHolesRTLO.Rtlo
  type LibMut[U <: Int] = (((SafeMod[((U * 2) + 9), 11] * 2) + (-2)) + (-3))
  val mutCheck = summon[Rtlo[LibMut, (-1)] =:= 618]
