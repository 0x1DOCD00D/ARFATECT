package arfatect.mut.refprobe.M2_global_state

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0144_RefCheck:
  import arfatect.mut.oh.M2_global_state.MutProg0144_OpenHolesRTLO.Rtlo
  type LibRefBase[U <: Int] <: Int = (U < 3) match { case true => (U + 9); case false => ((U < 17) match { case true => ((U * 3) - 6); case false => (SafeDiv[U, 4] + 4) }) }
  type LibRef[U <: Int] = (LibRefBase[U] + 5) - 5
  val refCheck0 = summon[Rtlo[LibRef, (-7)] =:= 124]
