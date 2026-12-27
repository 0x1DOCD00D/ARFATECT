package arfatect.mut.mutprobe.M4b_downstream_sink

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0292_MutCheck:
  import arfatect.mut.oh.M4b_downstream_sink.MutProg0292_OpenHolesRTLO.Rtlo
  type LibMut[U <: Int] = ((SafeDiv[((U + 6) * 5), 3] - 8) + 3)
  val mutCheck = summon[Rtlo[LibMut, 0] =:= 3649]
