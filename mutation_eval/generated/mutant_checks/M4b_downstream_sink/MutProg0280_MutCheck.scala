package arfatect.mut.mutprobe.M4b_downstream_sink

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0280_MutCheck:
  import arfatect.mut.oh.M4b_downstream_sink.MutProg0280_OpenHolesRTLO.Rtlo
  type LibMut[U <: Int] = ((SafeDiv[((U + 13) * 3), 3] - (-3)) + (-2))
  val mutCheck = summon[Rtlo[LibMut, (-5)] =:= 222]
