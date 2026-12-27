package arfatect.mut.refprobe.M2_global_state

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0101_RefCheck:
  import arfatect.mut.oh.M2_global_state.MutProg0101_OpenHolesRTLO.Rtlo
  type LibRefBase[U <: Int] <: Int = (U < 2) match { case true => (U + 7); case false => ((U < 20) match { case true => ((U * 3) - 5); case false => (SafeDiv[U, 4] + 14) }) }
  type LibRef[U <: Int] = (LibRefBase[U] + 5) - 5
  val refCheck0 = summon[Rtlo[LibRef, (-5)] =:= 137]
