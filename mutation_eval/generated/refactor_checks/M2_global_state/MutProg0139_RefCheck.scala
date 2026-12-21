package arfatect.mut.refprobe.M2_global_state

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0139_RefCheck:
  import arfatect.mut.oh.M2_global_state.MutProg0139_OpenHolesRTLO.Rtlo
  type LibRefBase[U <: Int] <: Int = (U < 3) match { case true => (U + 2); case false => ((U < 21) match { case true => ((U * 2) - 3); case false => (SafeDiv[U, 3] + 11) }) }
  type LibRef[U <: Int] = (LibRefBase[U] + 2) - 2
  val refCheck0 = summon[Rtlo[LibRef, 5] =:= 152]
