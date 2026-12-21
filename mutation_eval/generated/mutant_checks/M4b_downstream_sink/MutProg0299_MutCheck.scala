package arfatect.mut.mutprobe.M4b_downstream_sink

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0299_MutCheck:
  import arfatect.mut.oh.M4b_downstream_sink.MutProg0299_OpenHolesRTLO.Rtlo
  type LibMut[U <: Int] = (((SafeMod[((U * 3) + 2), 11] * 2) + 5) + (-3))
  val mutCheck = summon[Rtlo[LibMut, (-6)] =:= 2012]
