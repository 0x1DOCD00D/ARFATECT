package arfatect.mut.mutprobe.M4b_downstream_sink

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0286_MutCheck:
  import arfatect.mut.oh.M4b_downstream_sink.MutProg0286_OpenHolesRTLO.Rtlo
  type LibMut[U <: Int] = ((SafeDiv[((U + 4) * 5), 2] - (-5)) + 1)
  val mutCheck = summon[Rtlo[LibMut, 8] =:= (-1619)]
