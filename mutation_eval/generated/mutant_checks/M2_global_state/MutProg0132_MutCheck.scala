package arfatect.mut.mutprobe.M2_global_state

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0132_MutCheck:
  import arfatect.mut.oh.M2_global_state.MutProg0132_OpenHolesRTLO.Rtlo
  type LibMutBase[U <: Int] <: Int = (U < 2) match { case true => (U + 3); case false => ((U < 20) match { case true => ((U * 2) - 6); case false => (SafeDiv[U, 2] + 3) }) }
  type LibMut[U <: Int] = LibMutBase[U] + (-2)
  val mutCheck = summon[Rtlo[LibMut, 4] =:= 238]
