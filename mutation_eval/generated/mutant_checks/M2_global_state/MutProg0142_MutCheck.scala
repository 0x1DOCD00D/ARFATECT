package arfatect.mut.mutprobe.M2_global_state

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0142_MutCheck:
  import arfatect.mut.oh.M2_global_state.MutProg0142_OpenHolesRTLO.Rtlo
  type LibMut[U <: Int] = ((SafeDiv[((U + 10) * 3), 3] - 8) + 1)
  val mutCheck = summon[Rtlo[LibMut, (-6)] =:= (-531)]
