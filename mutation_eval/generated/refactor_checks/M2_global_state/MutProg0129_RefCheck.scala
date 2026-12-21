package arfatect.mut.refprobe.M2_global_state

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0129_RefCheck:
  import arfatect.mut.oh.M2_global_state.MutProg0129_OpenHolesRTLO.Rtlo
  type LibRefBase[U <: Int] <: Int = (U > 5) match { case true => ((U * (-2)) - 9); case false => ((U * 1) + 6) }
  type LibRef[U <: Int] = (LibRefBase[U] + 9) - 9
  val refCheck0 = summon[Rtlo[LibRef, (-6)] =:= (-712)]
