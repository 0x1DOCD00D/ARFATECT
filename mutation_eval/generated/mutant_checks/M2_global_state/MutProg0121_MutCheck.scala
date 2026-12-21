package arfatect.mut.mutprobe.M2_global_state

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0121_MutCheck:
  import arfatect.mut.oh.M2_global_state.MutProg0121_OpenHolesRTLO.Rtlo
  type LibMutBase[U <: Int] <: Int = (U > 23) match { case true => ((U * 3) - 14); case false => ((U * 1) + 4) }
  type LibMut[U <: Int] = LibMutBase[U] + 2
  val mutCheck = summon[Rtlo[LibMut, (-8)] =:= 1537]
