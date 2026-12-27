package arfatect.mut.refprobe.M2_global_state

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0134_RefCheck:
  import arfatect.mut.oh.M2_global_state.MutProg0134_OpenHolesRTLO.Rtlo
  type LibRefBase[U <: Int] <: Int = (U > 11) match { case true => ((U * 3) - 14); case false => ((U * 3) + 10) }
  type LibRef[U <: Int] = (LibRefBase[U] + 8) - 8
  val refCheck0 = summon[Rtlo[LibRef, (-8)] =:= 1485]
