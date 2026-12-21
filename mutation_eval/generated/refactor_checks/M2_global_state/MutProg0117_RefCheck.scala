package arfatect.mut.refprobe.M2_global_state

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0117_RefCheck:
  import arfatect.mut.oh.M2_global_state.MutProg0117_OpenHolesRTLO.Rtlo
  type LibRef[U <: Int] = (((SafeDiv[((U + 10) * 5), 3] - (-3)) + 2) - 2)
  val refCheck0 = summon[Rtlo[LibRef, (-4)] =:= (-13718)]
