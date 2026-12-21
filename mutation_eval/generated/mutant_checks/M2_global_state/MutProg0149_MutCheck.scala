package arfatect.mut.mutprobe.M2_global_state

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0149_MutCheck:
  import arfatect.mut.oh.M2_global_state.MutProg0149_OpenHolesRTLO.Rtlo
  type LibMut[U <: Int] = ((SafeDiv[((U + 13) * 3), 3] - (-1)) + (-2))
  val mutCheck = summon[Rtlo[LibMut, (-5)] =:= 1628]
