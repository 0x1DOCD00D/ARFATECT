package arfatect.mut.refprobe.M4b_downstream_sink

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0292_RefCheck:
  import arfatect.mut.oh.M4b_downstream_sink.MutProg0292_OpenHolesRTLO.Rtlo
  type LibRef[U <: Int] = (((SafeDiv[((U + 6) * 5), 3] - 8) + 9) - 9)
  val refCheck0 = summon[Rtlo[LibRef, 0] =:= 3649]
