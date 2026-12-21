package arfatect.mut.mutprobe.M4b_downstream_sink

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0253_MutCheck:
  import arfatect.mut.oh.M4b_downstream_sink.MutProg0253_OpenHolesRTLO.Rtlo
  type LibMut[U <: Int] = (((SafeMod[((U * 5) + 5), 9] * 4) + (-5)) + 3)
  val mutCheck = summon[Rtlo[LibMut, 6] =:= (-77)]
