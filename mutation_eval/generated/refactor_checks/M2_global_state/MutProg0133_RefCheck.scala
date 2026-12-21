package arfatect.mut.refprobe.M2_global_state

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0133_RefCheck:
  import arfatect.mut.oh.M2_global_state.MutProg0133_OpenHolesRTLO.Rtlo
  type LibRefBase[U <: Int] <: Int = (U < 6) match { case true => (U + 9); case false => ((U < 21) match { case true => ((U * 2) - 5); case false => (SafeDiv[U, 3] + 10) }) }
  type LibRef[U <: Int] = (LibRefBase[U] + 7) - 7
  val refCheck0 = summon[Rtlo[LibRef, (-3)] =:= 146]
