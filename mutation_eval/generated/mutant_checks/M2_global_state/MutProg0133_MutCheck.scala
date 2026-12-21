package arfatect.mut.mutprobe.M2_global_state

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0133_MutCheck:
  import arfatect.mut.oh.M2_global_state.MutProg0133_OpenHolesRTLO.Rtlo
  type LibMutBase[U <: Int] <: Int = (U < 6) match { case true => (U + 9); case false => ((U < 21) match { case true => ((U * 2) - 5); case false => (SafeDiv[U, 3] + 10) }) }
  type LibMut[U <: Int] = LibMutBase[U] + 4
  val mutCheck = summon[Rtlo[LibMut, (-3)] =:= 146]
