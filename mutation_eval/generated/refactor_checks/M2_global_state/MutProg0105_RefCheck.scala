package arfatect.mut.refprobe.M2_global_state

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0105_RefCheck:
  import arfatect.mut.oh.M2_global_state.MutProg0105_OpenHolesRTLO.Rtlo
  type LibRef[U <: Int] = ((((SafeMod[((U * 2) + 3), 7] * 2) + (-1)) + 2) - 2)
  val refCheck0 = summon[Rtlo[LibRef, (-6)] =:= (-663)]
