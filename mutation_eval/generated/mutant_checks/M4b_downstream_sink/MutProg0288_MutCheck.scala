package arfatect.mut.mutprobe.M4b_downstream_sink

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0288_MutCheck:
  import arfatect.mut.oh.M4b_downstream_sink.MutProg0288_OpenHolesRTLO.Rtlo
  type LibMut[U <: Int] = ((SafeDiv[((U + 3) * 4), 2] - 8) + (-2))
  val mutCheck = summon[Rtlo[LibMut, (-8)] =:= 3810]
