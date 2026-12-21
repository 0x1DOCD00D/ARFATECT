package arfatect.mut.refprobe.M2_global_state

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0143_RefCheck:
  import arfatect.mut.oh.M2_global_state.MutProg0143_OpenHolesRTLO.Rtlo
  type LibRefBase[U <: Int] <: Int = (U < (-2)) match { case true => (U + 8); case false => ((U < 6) match { case true => ((U * 3) - 6); case false => (SafeDiv[U, 3] + 10) }) }
  type LibRef[U <: Int] = (LibRefBase[U] + 8) - 8
  val refCheck0 = summon[Rtlo[LibRef, 3] =:= 222]
