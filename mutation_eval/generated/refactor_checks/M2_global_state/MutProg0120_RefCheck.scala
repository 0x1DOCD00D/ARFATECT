package arfatect.mut.refprobe.M2_global_state

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0120_RefCheck:
  import arfatect.mut.oh.M2_global_state.MutProg0120_OpenHolesRTLO.Rtlo
  type LibRef[U <: Int] = (((SafeDiv[((U + 7) * 5), 3] - (-4)) + 7) - 7)
  val refCheck0 = summon[Rtlo[LibRef, 7] =:= (-33057)]
