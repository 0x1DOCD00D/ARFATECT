package arfatect.mut.refprobe.M2_global_state

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0124_RefCheck:
  import arfatect.mut.oh.M2_global_state.MutProg0124_OpenHolesRTLO.Rtlo
  type LibRef[U <: Int] = (((SafeDiv[((U + 6) * 3), 2] - 5) + 5) - 5)
  val refCheck0 = summon[Rtlo[LibRef, (-7)] =:= 597]
