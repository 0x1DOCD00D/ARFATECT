package arfatect.mut.mutprobe.M2_global_state

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0140_MutCheck:
  import arfatect.mut.oh.M2_global_state.MutProg0140_OpenHolesRTLO.Rtlo
  type LibMut[U <: Int] = ((SafeDiv[((U + 5) * 5), 3] - (-3)) + 3)
  val mutCheck = summon[Rtlo[LibMut, 0] =:= 345]
