package arfatect.mut.mutprobe.M2_global_state

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0108_MutCheck:
  import arfatect.mut.oh.M2_global_state.MutProg0108_OpenHolesRTLO.Rtlo
  type LibMutBase[U <: Int] <: Int = (U < 4) match { case true => (U + 2); case false => ((U < 11) match { case true => ((U * 2) - 6); case false => (SafeDiv[U, 4] + 3) }) }
  type LibMut[U <: Int] = LibMutBase[U] + (-2)
  val mutCheck = summon[Rtlo[LibMut, 2] =:= 51]
