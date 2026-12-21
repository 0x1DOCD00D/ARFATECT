package arfatect.mut.mutprobe.M2_global_state

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0100_MutCheck:
  import arfatect.mut.oh.M2_global_state.MutProg0100_OpenHolesRTLO.Rtlo
  type LibMut[U <: Int] = ((SafeDiv[((U + 13) * 4), 3] - 4) + 1)
  val mutCheck = summon[Rtlo[LibMut, 0] =:= 165]
