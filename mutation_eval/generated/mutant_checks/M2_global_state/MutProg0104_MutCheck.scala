package arfatect.mut.mutprobe.M2_global_state

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0104_MutCheck:
  import arfatect.mut.oh.M2_global_state.MutProg0104_OpenHolesRTLO.Rtlo
  type LibMutBase[U <: Int] <: Int = (U < (-2)) match { case true => (U + 7); case false => ((U < 3) match { case true => ((U * 2) - 3); case false => (SafeDiv[U, 3] + 12) }) }
  type LibMut[U <: Int] = LibMutBase[U] + 2
  val mutCheck = summon[Rtlo[LibMut, (-4)] =:= (-11688)]
