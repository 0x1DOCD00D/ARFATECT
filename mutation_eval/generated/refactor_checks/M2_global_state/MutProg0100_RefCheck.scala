package arfatect.mut.refprobe.M2_global_state

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0100_RefCheck:
  import arfatect.mut.oh.M2_global_state.MutProg0100_OpenHolesRTLO.Rtlo
  type LibRef[U <: Int] = (((SafeDiv[((U + 13) * 4), 3] - 4) + 8) - 8)
  val refCheck0 = summon[Rtlo[LibRef, 0] =:= 165]
