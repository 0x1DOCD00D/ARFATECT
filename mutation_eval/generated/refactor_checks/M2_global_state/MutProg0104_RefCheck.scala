package arfatect.mut.refprobe.M2_global_state

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0104_RefCheck:
  import arfatect.mut.oh.M2_global_state.MutProg0104_OpenHolesRTLO.Rtlo
  type LibRefBase[U <: Int] <: Int = (U < (-2)) match { case true => (U + 7); case false => ((U < 3) match { case true => ((U * 2) - 3); case false => (SafeDiv[U, 3] + 12) }) }
  type LibRef[U <: Int] = (LibRefBase[U] + 6) - 6
  val refCheck0 = summon[Rtlo[LibRef, (-4)] =:= (-11688)]
