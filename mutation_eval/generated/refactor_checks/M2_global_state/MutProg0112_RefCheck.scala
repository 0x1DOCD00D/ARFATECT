package arfatect.mut.refprobe.M2_global_state

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0112_RefCheck:
  import arfatect.mut.oh.M2_global_state.MutProg0112_OpenHolesRTLO.Rtlo
  type LibRefBase[U <: Int] <: Int = (U < 1) match { case true => (U + 10); case false => ((U < 18) match { case true => ((U * 2) - 2); case false => (SafeDiv[U, 4] + 12) }) }
  type LibRef[U <: Int] = (LibRefBase[U] + 3) - 3
  val refCheck0 = summon[Rtlo[LibRef, 3] =:= 235]
