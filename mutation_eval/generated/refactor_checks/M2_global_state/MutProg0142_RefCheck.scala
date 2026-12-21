package arfatect.mut.refprobe.M2_global_state

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0142_RefCheck:
  import arfatect.mut.oh.M2_global_state.MutProg0142_OpenHolesRTLO.Rtlo
  type LibRef[U <: Int] = (((SafeDiv[((U + 10) * 3), 3] - 8) + 4) - 4)
  val refCheck0 = summon[Rtlo[LibRef, (-6)] =:= (-531)]
