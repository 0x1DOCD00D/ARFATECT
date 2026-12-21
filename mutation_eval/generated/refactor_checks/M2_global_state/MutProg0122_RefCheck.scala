package arfatect.mut.refprobe.M2_global_state

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0122_RefCheck:
  import arfatect.mut.oh.M2_global_state.MutProg0122_OpenHolesRTLO.Rtlo
  type LibRef[U <: Int] = ((((SafeMod[((U * 5) + 8), 5] * 3) + 5) + 7) - 7)
  val refCheck0 = summon[Rtlo[LibRef, (-7)] =:= 65]
