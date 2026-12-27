package arfatect.mut.refprobe.M2_global_state

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0110_RefCheck:
  import arfatect.mut.oh.M2_global_state.MutProg0110_OpenHolesRTLO.Rtlo
  type LibRefBase[U <: Int] <: Int = (U < 4) match { case true => (U + 7); case false => ((U < 21) match { case true => ((U * 2) - 9); case false => (SafeDiv[U, 4] + 9) }) }
  type LibRef[U <: Int] = (LibRefBase[U] + 2) - 2
  val refCheck0 = summon[Rtlo[LibRef, (-7)] =:= 252]
