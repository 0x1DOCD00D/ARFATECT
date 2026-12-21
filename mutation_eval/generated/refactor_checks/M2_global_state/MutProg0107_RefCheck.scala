package arfatect.mut.refprobe.M2_global_state

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0107_RefCheck:
  import arfatect.mut.oh.M2_global_state.MutProg0107_OpenHolesRTLO.Rtlo
  type LibRefBase[U <: Int] <: Int = (U < (-1)) match { case true => (U + 7); case false => ((U < 9) match { case true => ((U * 2) - 7); case false => (SafeDiv[U, 2] + 4) }) }
  type LibRef[U <: Int] = (LibRefBase[U] + 9) - 9
  val refCheck0 = summon[Rtlo[LibRef, (-1)] =:= (-3283)]
