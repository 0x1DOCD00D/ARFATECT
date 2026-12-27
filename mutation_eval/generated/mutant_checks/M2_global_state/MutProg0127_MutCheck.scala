package arfatect.mut.mutprobe.M2_global_state

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0127_MutCheck:
  import arfatect.mut.oh.M2_global_state.MutProg0127_OpenHolesRTLO.Rtlo
  type LibMut[U <: Int] = (((SafeMod[((U * 3) + 4), 11] * 4) + 0) + 3)
  val mutCheck = summon[Rtlo[LibMut, (-6)] =:= 1387]
