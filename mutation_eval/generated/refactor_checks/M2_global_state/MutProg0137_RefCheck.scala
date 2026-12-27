package arfatect.mut.refprobe.M2_global_state

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0137_RefCheck:
  import arfatect.mut.oh.M2_global_state.MutProg0137_OpenHolesRTLO.Rtlo
  type LibRef[U <: Int] = (((SafeDiv[((U + 10) * 4), 2] - (-1)) + 6) - 6)
  val refCheck0 = summon[Rtlo[LibRef, (-8)] =:= 1190]
