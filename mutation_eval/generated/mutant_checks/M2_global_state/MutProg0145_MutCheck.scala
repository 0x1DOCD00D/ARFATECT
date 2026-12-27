package arfatect.mut.mutprobe.M2_global_state

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0145_MutCheck:
  import arfatect.mut.oh.M2_global_state.MutProg0145_OpenHolesRTLO.Rtlo
  type LibMutBase[U <: Int] <: Int = (U > 4) match { case true => ((U * (-2)) - 4); case false => ((U * 3) + 2) }
  type LibMut[U <: Int] = LibMutBase[U] + 3
  val mutCheck = summon[Rtlo[LibMut, (-1)] =:= (-15248)]
