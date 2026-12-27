package arfatect.mut.mutprobe.M2_global_state

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0139_MutCheck:
  import arfatect.mut.oh.M2_global_state.MutProg0139_OpenHolesRTLO.Rtlo
  type LibMutBase[U <: Int] <: Int = (U < 3) match { case true => (U + 2); case false => ((U < 21) match { case true => ((U * 2) - 3); case false => (SafeDiv[U, 3] + 11) }) }
  type LibMut[U <: Int] = LibMutBase[U] + (-2)
  val mutCheck = summon[Rtlo[LibMut, 5] =:= 152]
