package arfatect.mut.refprobe.M2_global_state

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0109_RefCheck:
  import arfatect.mut.oh.M2_global_state.MutProg0109_OpenHolesRTLO.Rtlo
  type LibRefBase[U <: Int] <: Int = (U > 20) match { case true => ((U * 2) - 15); case false => ((U * 3) + 1) }
  type LibRef[U <: Int] = (LibRefBase[U] + 4) - 4
  val refCheck0 = summon[Rtlo[LibRef, 4] =:= 911]
