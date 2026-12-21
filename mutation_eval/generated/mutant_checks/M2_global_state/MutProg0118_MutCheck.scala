package arfatect.mut.mutprobe.M2_global_state

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0118_MutCheck:
  import arfatect.mut.oh.M2_global_state.MutProg0118_OpenHolesRTLO.Rtlo
  type LibMutBase[U <: Int] <: Int = (U < 4) match { case true => (U + 7); case false => ((U < 11) match { case true => ((U * 2) - 8); case false => (SafeDiv[U, 3] + 9) }) }
  type LibMut[U <: Int] = LibMutBase[U] + (-2)
  val mutCheck = summon[Rtlo[LibMut, (-3)] =:= (-2837)]
