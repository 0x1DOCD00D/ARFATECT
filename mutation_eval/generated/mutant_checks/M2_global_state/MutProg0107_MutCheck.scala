package arfatect.mut.mutprobe.M2_global_state

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0107_MutCheck:
  import arfatect.mut.oh.M2_global_state.MutProg0107_OpenHolesRTLO.Rtlo
  type LibMutBase[U <: Int] <: Int = (U < (-1)) match { case true => (U + 7); case false => ((U < 9) match { case true => ((U * 2) - 7); case false => (SafeDiv[U, 2] + 4) }) }
  type LibMut[U <: Int] = LibMutBase[U] + 2
  val mutCheck = summon[Rtlo[LibMut, (-1)] =:= (-3283)]
