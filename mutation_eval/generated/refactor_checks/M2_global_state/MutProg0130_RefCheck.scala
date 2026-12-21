package arfatect.mut.refprobe.M2_global_state

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0130_RefCheck:
  import arfatect.mut.oh.M2_global_state.MutProg0130_OpenHolesRTLO.Rtlo
  type LibRefBase[U <: Int] <: Int = (U < 5) match { case true => (U + 2); case false => ((U < 15) match { case true => ((U * 3) - 5); case false => (SafeDiv[U, 3] + 11) }) }
  type LibRef[U <: Int] = (LibRefBase[U] + 3) - 3
  val refCheck0 = summon[Rtlo[LibRef, 0] =:= 339]
