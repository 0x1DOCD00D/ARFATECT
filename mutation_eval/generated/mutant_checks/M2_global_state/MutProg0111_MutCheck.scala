package arfatect.mut.mutprobe.M2_global_state

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0111_MutCheck:
  import arfatect.mut.oh.M2_global_state.MutProg0111_OpenHolesRTLO.Rtlo
  type LibMut[U <: Int] = ((SafeDiv[((U + 4) * 4), 2] - 5) + 3)
  val mutCheck = summon[Rtlo[LibMut, (-8)] =:= 621]
