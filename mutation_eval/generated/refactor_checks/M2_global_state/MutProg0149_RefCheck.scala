package arfatect.mut.refprobe.M2_global_state

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0149_RefCheck:
  import arfatect.mut.oh.M2_global_state.MutProg0149_OpenHolesRTLO.Rtlo
  type LibRef[U <: Int] = (((SafeDiv[((U + 13) * 3), 3] - (-1)) + 9) - 9)
  val refCheck0 = summon[Rtlo[LibRef, (-5)] =:= 1628]
