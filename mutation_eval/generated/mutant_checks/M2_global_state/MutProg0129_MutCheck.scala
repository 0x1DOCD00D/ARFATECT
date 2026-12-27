package arfatect.mut.mutprobe.M2_global_state

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0129_MutCheck:
  import arfatect.mut.oh.M2_global_state.MutProg0129_OpenHolesRTLO.Rtlo
  type LibMutBase[U <: Int] <: Int = (U > 5) match { case true => ((U * (-2)) - 9); case false => ((U * 1) + 6) }
  type LibMut[U <: Int] = LibMutBase[U] + 3
  val mutCheck = summon[Rtlo[LibMut, (-6)] =:= (-712)]
