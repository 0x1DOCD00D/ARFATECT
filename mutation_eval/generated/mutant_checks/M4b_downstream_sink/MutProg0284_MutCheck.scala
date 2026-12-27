package arfatect.mut.mutprobe.M4b_downstream_sink

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0284_MutCheck:
  import arfatect.mut.oh.M4b_downstream_sink.MutProg0284_OpenHolesRTLO.Rtlo
  type LibMut[U <: Int] = (((SafeMod[((U * 5) + 10), 9] * 4) + 5) + 3)
  val mutCheck = summon[Rtlo[LibMut, 4] =:= (-14)]
