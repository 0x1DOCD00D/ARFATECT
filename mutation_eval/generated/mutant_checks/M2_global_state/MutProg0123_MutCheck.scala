package arfatect.mut.mutprobe.M2_global_state

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0123_MutCheck:
  import arfatect.mut.oh.M2_global_state.MutProg0123_OpenHolesRTLO.Rtlo
  type LibMut[U <: Int] = ((SafeDiv[((U + 6) * 3), 2] - (-4)) + 1)
  val mutCheck = summon[Rtlo[LibMut, (-5)] =:= 4366]
