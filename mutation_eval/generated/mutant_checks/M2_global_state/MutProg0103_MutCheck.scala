package arfatect.mut.mutprobe.M2_global_state

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0103_MutCheck:
  import arfatect.mut.oh.M2_global_state.MutProg0103_OpenHolesRTLO.Rtlo
  type LibMutBase[U <: Int] <: Int = (U > 10) match { case true => ((U * 3) - 10); case false => ((U * 1) + 5) }
  type LibMut[U <: Int] = LibMutBase[U] + 1
  val mutCheck = summon[Rtlo[LibMut, 4] =:= 95]
