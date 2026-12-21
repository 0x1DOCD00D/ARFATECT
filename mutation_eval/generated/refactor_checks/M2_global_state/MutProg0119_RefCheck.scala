package arfatect.mut.refprobe.M2_global_state

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0119_RefCheck:
  import arfatect.mut.oh.M2_global_state.MutProg0119_OpenHolesRTLO.Rtlo
  type LibRefBase[U <: Int] <: Int = (U > (-2)) match { case true => ((U * 2) - 15); case false => ((U * 1) + 6) }
  type LibRef[U <: Int] = (LibRefBase[U] + 8) - 8
  val refCheck0 = summon[Rtlo[LibRef, (-5)] =:= 619]
