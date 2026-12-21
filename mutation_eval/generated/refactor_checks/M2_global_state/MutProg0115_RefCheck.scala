package arfatect.mut.refprobe.M2_global_state

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0115_RefCheck:
  import arfatect.mut.oh.M2_global_state.MutProg0115_OpenHolesRTLO.Rtlo
  type LibRefBase[U <: Int] <: Int = (U > 18) match { case true => ((U * 2) - 5); case false => ((U * 1) + 9) }
  type LibRef[U <: Int] = (LibRefBase[U] + 6) - 6
  val refCheck0 = summon[Rtlo[LibRef, (-6)] =:= 734]
