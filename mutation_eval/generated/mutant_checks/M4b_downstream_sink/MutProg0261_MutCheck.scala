package arfatect.mut.mutprobe.M4b_downstream_sink

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0261_MutCheck:
  import arfatect.mut.oh.M4b_downstream_sink.MutProg0261_OpenHolesRTLO.Rtlo
  type LibMut[U <: Int] = (((SafeMod[((U * 2) + 4), 9] * 2) + 3) + (-3))
  val mutCheck = summon[Rtlo[LibMut, (-8)] =:= 850]
