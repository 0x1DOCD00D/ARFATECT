package arfatect.mut.mutprobe.M4b_downstream_sink

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0255_MutCheck:
  import arfatect.mut.oh.M4b_downstream_sink.MutProg0255_OpenHolesRTLO.Rtlo
  type LibMut[U <: Int] = ((SafeDiv[((U + 6) * 3), 3] - 7) + (-2))
  val mutCheck = summon[Rtlo[LibMut, (-7)] =:= (-111)]
