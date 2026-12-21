package arfatect.mut.refprobe.M2_global_state

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0113_RefCheck:
  import arfatect.mut.oh.M2_global_state.MutProg0113_OpenHolesRTLO.Rtlo
  type LibRefBase[U <: Int] <: Int = (U < (-2)) match { case true => (U + 6); case false => ((U < 16) match { case true => ((U * 2) - 9); case false => (SafeDiv[U, 3] + 9) }) }
  type LibRef[U <: Int] = (LibRefBase[U] + 7) - 7
  val refCheck0 = summon[Rtlo[LibRef, (-7)] =:= 275]
