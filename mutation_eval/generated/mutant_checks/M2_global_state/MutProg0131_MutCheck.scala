package arfatect.mut.mutprobe.M2_global_state

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0131_MutCheck:
  import arfatect.mut.oh.M2_global_state.MutProg0131_OpenHolesRTLO.Rtlo
  type LibMutBase[U <: Int] <: Int = (U > 19) match { case true => ((U * (-2)) - 15); case false => ((U * 3) + 1) }
  type LibMut[U <: Int] = LibMutBase[U] + 3
  val mutCheck = summon[Rtlo[LibMut, (-7)] =:= (-560)]
