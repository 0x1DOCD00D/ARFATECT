package arfatect.mut.refprobe.M2_global_state

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0136_RefCheck:
  import arfatect.mut.oh.M2_global_state.MutProg0136_OpenHolesRTLO.Rtlo
  type LibRef[U <: Int] = ((((SafeMod[((U * 5) + 1), 11] * 4) + 4) + 4) - 4)
  val refCheck0 = summon[Rtlo[LibRef, (-7)] =:= (-11)]
