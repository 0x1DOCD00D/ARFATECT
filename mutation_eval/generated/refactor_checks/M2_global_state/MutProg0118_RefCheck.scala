package arfatect.mut.refprobe.M2_global_state

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0118_RefCheck:
  import arfatect.mut.oh.M2_global_state.MutProg0118_OpenHolesRTLO.Rtlo
  type LibRefBase[U <: Int] <: Int = (U < 4) match { case true => (U + 7); case false => ((U < 11) match { case true => ((U * 2) - 8); case false => (SafeDiv[U, 3] + 9) }) }
  type LibRef[U <: Int] = (LibRefBase[U] + 5) - 5
  val refCheck0 = summon[Rtlo[LibRef, (-3)] =:= (-2837)]
