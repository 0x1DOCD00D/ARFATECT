package arfatect.mut.refprobe.M2_global_state

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0123_RefCheck:
  import arfatect.mut.oh.M2_global_state.MutProg0123_OpenHolesRTLO.Rtlo
  type LibRef[U <: Int] = (((SafeDiv[((U + 6) * 3), 2] - (-4)) + 7) - 7)
  val refCheck0 = summon[Rtlo[LibRef, (-5)] =:= 4366]
