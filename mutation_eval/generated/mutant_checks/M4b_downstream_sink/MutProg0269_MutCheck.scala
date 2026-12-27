package arfatect.mut.mutprobe.M4b_downstream_sink

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0269_MutCheck:
  import arfatect.mut.oh.M4b_downstream_sink.MutProg0269_OpenHolesRTLO.Rtlo
  type LibMut[U <: Int] = (((SafeMod[((U * 5) + 5), 11] * 2) + 7) + 2)
  val mutCheck = summon[Rtlo[LibMut, (-5)] =:= 1424]
